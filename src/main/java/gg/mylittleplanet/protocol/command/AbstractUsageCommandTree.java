package gg.mylittleplanet.protocol.command;

import dev.jorel.commandapi.AbstractArgumentTree;
import dev.jorel.commandapi.AbstractCommandTree;
import dev.jorel.commandapi.arguments.AbstractArgument;
import dev.jorel.commandapi.executors.CommandArguments;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.function.BiFunction;

/**
 * Abstract command tree that provides usage help and incorrect usage feedback.
 * Supports nested argument trees and dynamic usage string generation.
 * 
 * @param <Impl> The implementation type (for method chaining)
 * @param <Argument> The argument type for this platform
 * @param <CommandSender> The command sender type for this platform
 */
public abstract class AbstractUsageCommandTree<
        Impl extends AbstractUsageCommandTree<Impl, Argument, CommandSender>,
        Argument extends AbstractArgument<?, ?, Argument, CommandSender>,
        CommandSender
        > extends AbstractCommandTree<Impl, Argument, CommandSender> {

    /**
     * Message shown on incorrect usage. Use <usage> as placeholder.
     */
    protected @NotNull String incorrectUsageMsg = "<red>Incorrect command usage. Correct usage: <usage>";

    private final List<AbstractArgumentTree<?, Argument, CommandSender>[]> treeNodes = new ArrayList<>();

    /**
     * Creates a new AbstractUsageCommandTree for the given command name.
     *
     * @param commandName the root command name
     */
    public AbstractUsageCommandTree(@NotNull String commandName) {
        super(commandName);
    }

    /**
     * Sets the incorrect usage message.
     *
     * @param message the message with <usage> placeholder
     * @return this instance for chaining
     */
    @SuppressWarnings("unchecked")
    public Impl withIncorrectUsageMessage(@NotNull String message) {
        this.incorrectUsageMsg = message;
        return (Impl) this;
    }

    /**
     * Called to initialize the command tree. Sets up default executor if none exists.
     */
    public void load() {
        if (!this.getExecutor().hasAnyExecutors()) {
            this.executesWithHelp((sender, args) -> this.sendHelpUsage(sender, args, null));
        }
    }

    /**
     * Platform-specific method to set an executor that shows help.
     * Implementations should call their platform's executes() method.
     *
     * @param handler the handler function
     */
    protected abstract void executesWithHelp(BiFunction<CommandSender, CommandArguments, Integer> handler);

    /**
     * Platform-specific method to set an executor on an argument that shows help.
     *
     * @param argument the argument to set executor on
     * @param handler the handler function
     */
    protected abstract void setArgumentHelpExecutor(
            Argument argument,
            BiFunction<CommandSender, CommandArguments, Integer> handler
    );

    /**
     * Platform-specific method to send the usage message to the sender.
     *
     * @param sender the command sender
     * @param usageString the formatted usage string
     */
    protected abstract void sendUsageMessage(CommandSender sender, String usageString);

    /**
     * Platform-specific method to check if an argument is a multi-literal type.
     *
     * @param arg the argument to check
     * @return the literals if multi-literal, null otherwise
     */
    protected abstract @Nullable String[] getMultiLiteralValues(AbstractArgument<?, ?, ?, ?> arg);

    /**
     * Adds a nested argument tree with usage tracking.
     *
     * @param trees argument trees to nest
     * @return this tree for chaining
     */
    @SafeVarargs
    @SuppressWarnings("unchecked")
    public final Impl thenNestedWithUsage(AbstractArgumentTree<?, Argument, CommandSender>... trees) {
        if (trees.length > 0) {
            treeNodes.add(trees);

            AbstractArgumentTree<?, Argument, CommandSender> combined = trees[trees.length - 1];
            for (int i = trees.length - 2; i >= 0; --i) {
                combined = trees[i].then(combined);
            }

            this.setHelpExecutor(trees);
            return this.then(combined);
        }
        return (Impl) this;
    }

    @Override
    @SuppressWarnings("unchecked")
    public Impl then(AbstractArgumentTree<?, Argument, CommandSender> tree) {
        treeNodes.add(new AbstractArgumentTree[]{tree});
        this.setHelpExecutor(tree);
        return super.then(tree);
    }

    /**
     * Sets help executors for the given argument trees.
     *
     * @param trees argument trees
     */
    @SafeVarargs
    @SuppressWarnings("unchecked")
    private void setHelpExecutor(AbstractArgumentTree<?, Argument, CommandSender>... trees) {
        for (final AbstractArgumentTree<?, Argument, CommandSender> tree : trees) {
            final AbstractArgument<?, ?, Argument, CommandSender>[] cmdArgs = Arrays.stream(trees)
                    .filter(t -> t instanceof AbstractArgument)
                    .map(t -> (AbstractArgument<?, ?, Argument, CommandSender>) t)
                    .toArray(AbstractArgument[]::new);

            if (tree instanceof AbstractArgument<?, ?, ?, ?> arg && !arg.getExecutor().hasAnyExecutors()) {
                int currentArgIndex = -1;
                for (int i = 0; i < trees.length; i++) {
                    if (trees[i].equals(tree)) {
                        currentArgIndex = i;
                        break;
                    }
                }

                boolean shouldSkipHelp = false;
                for (AbstractArgumentTree<?, Argument, CommandSender>[] treeNode : treeNodes) {
                    if (treeNode == trees) continue;

                    if (treeNode.length > currentArgIndex) {
                        boolean pathMatches = true;
                        for (int i = 0; i <= currentArgIndex; i++) {
                            String currentUsage = this.getUsageString((AbstractArgument<?, ?, ?, ?>) trees[i]);
                            String treeUsage = this.getUsageString((AbstractArgument<?, ?, ?, ?>) treeNode[i]);
                            if (!currentUsage.equals(treeUsage)) {
                                pathMatches = false;
                                break;
                            }
                        }

                        if (pathMatches) {
                            if (treeNode[currentArgIndex] instanceof AbstractArgument<?, ?, ?, ?> nodeArg 
                                    && nodeArg.getExecutor().hasAnyExecutors()) {
                                shouldSkipHelp = true;
                                break;
                            }
                        }
                    }
                }

                if (!shouldSkipHelp) {
                    final Argument finalArg = (Argument) arg;
                    
                    this.setArgumentHelpExecutor(finalArg, (sender, args) -> 
                            this.sendHelpUsage(sender, args, finalArg, cmdArgs));
                }
            }
        }
    }

    /**
     * Sends usage help to the sender, building the usage string from matching argument trees.
     */
    @SafeVarargs
    private int sendHelpUsage(
            CommandSender sender,
            CommandArguments args,
            @Nullable Argument arg,
            AbstractArgument<?, ?, Argument, CommandSender>... cmdArgs
    ) {
        final List<AbstractArgument<?, ?, Argument, CommandSender>> usedArgs = new ArrayList<>();
        for (AbstractArgument<?, ?, Argument, CommandSender> cmdArg : cmdArgs) {
            usedArgs.add(cmdArg);
            if (cmdArg.equals(arg)) break;
        }

        final List<AbstractArgumentTree<?, Argument, CommandSender>[]> matchingTrees = treeNodes.stream()
                .filter(treeSet -> {
                    if (treeSet.length < usedArgs.size()) return false;
                    for (int i = 0; i < usedArgs.size(); i++) {
                        final AbstractArgumentTree<?, ?, ?> t = treeSet[i];
                        final String usedHelpString = this.getUsageString(usedArgs.get(i));
                        final String treeHelpString = this.getUsageString((AbstractArgument<?, ?, ?, ?>) t);
                        if (!usedHelpString.equals(treeHelpString)) return false;
                    }
                    return true;
                })
                .toList();

        final StringBuilder usageString = new StringBuilder(this.getName());

        if (!matchingTrees.isEmpty()) {
            final AbstractArgumentTree<?, Argument, CommandSender>[] longestTree = matchingTrees.stream()
                    .max(Comparator.comparingInt(arr -> arr.length))
                    .orElse(matchingTrees.getFirst());

            if (matchingTrees.size() > 1) {
                int divergeIndex = usedArgs.size();
                for (int i = usedArgs.size(); i < longestTree.length; i++) {
                    final String first = this.getUsageString((AbstractArgument<?, ?, ?, ?>) longestTree[i]);
                    final int finalI = i;
                    final boolean allSame = matchingTrees.stream()
                            .filter(arr -> arr.length > finalI)
                            .allMatch(arr -> this.getUsageString((AbstractArgument<?, ?, ?, ?>) arr[finalI]).equals(first));

                    if (!allSame || matchingTrees.stream().anyMatch(arr -> arr.length <= finalI)) {
                        divergeIndex = i;
                        break;
                    }
                }

                for (int i = 0; i < divergeIndex; i++) {
                    usageString.append(" ").append(this.getUsageString((AbstractArgument<?, ?, ?, ?>) longestTree[i]));
                }

                if (divergeIndex < longestTree.length) {
                    int finalDivergeIndex = divergeIndex;
                    final List<String> options = matchingTrees.stream()
                            .filter(arr -> arr.length > finalDivergeIndex)
                            .map(arr -> this.getUsageString((AbstractArgument<?, ?, ?, ?>) arr[finalDivergeIndex]))
                            .distinct()
                            .toList();

                    if (options.size() > 1) {
                        usageString.append(" (").append(String.join(")(", options)).append(")");
                    } else if (!options.isEmpty()) {
                        for (int i = divergeIndex; i < longestTree.length; i++) {
                            usageString.append(" ").append(this.getUsageString((AbstractArgument<?, ?, ?, ?>) longestTree[i]));
                        }
                    }
                }
            } else {
                for (AbstractArgumentTree<?, Argument, CommandSender> argumentTree : longestTree) {
                    usageString.append(" ").append(this.getUsageString((AbstractArgument<?, ?, ?, ?>) argumentTree));
                }
            }
        }

        this.sendUsageMessage(sender, usageString.toString());
        return 1;
    }

    /**
     * Returns the usage string for the given argument.
     */
    private String getUsageString(AbstractArgument<?, ?, ?, ?> arg) {
        if (arg.isOptional()) {
            return "[" + arg.getNodeName() + "]";
        }

        String[] multiLiterals = getMultiLiteralValues(arg);
        if (multiLiterals != null) {
            return String.join("|", multiLiterals);
        }

        return arg.getHelpString();
    }
}