package com.planetrealms.protocol.ai.chat;

/**
 * Runtime AI chat filter usage statistics reported by one backend server.
 *
 * @param aiRequests number of AI classification requests started
 * @param completedRequests number of successfully completed AI classification requests
 * @param localMatches number of messages handled by the learned local filter cache
 * @param aiViolations number of violations detected by the AI
 * @param apiErrors number of failed API requests or response parsing failures
 * @param inputTokens total input tokens reported by the API
 * @param cachedInputTokens total cached input tokens reported by the API
 * @param outputTokens total output tokens reported by the API
 * @param totalLatencyMillis cumulative latency of completed AI requests
 * @param learnedFilterCount number of learned filters currently loaded by the backend
 */
public record ProtocolAiChatUsageData(
        long aiRequests,
        long completedRequests,
        long localMatches,
        long aiViolations,
        long apiErrors,
        long inputTokens,
        long cachedInputTokens,
        long outputTokens,
        long totalLatencyMillis,
        int learnedFilterCount
) {

    /**
     * Returns the average latency of completed AI requests.
     *
     * @return average latency in milliseconds, or zero when no requests completed
     */
    public long averageLatencyMillis() {
        return this.completedRequests == 0
                ? 0
                : this.totalLatencyMillis / this.completedRequests;
    }
}
