export const retryWithBackoff = async (fn, maxRetries = 3, initialDelay = 1000, maxDelay = 8000) => {
  let attempt = 0;
  while (true) {
    try {
      return await fn();
    } catch (error) {
      attempt++;
      const status = error.status || error.statusCode || (error.response && error.response.status);

      // Do not retry on 400, 401, 403, 404 (non-recoverable client errors)
      const nonRetryable = [400, 401, 403, 404];
      if (nonRetryable.includes(status) || attempt > maxRetries) {
        throw error;
      }

      // Calculate exponential backoff with random jitter
      const delay = Math.min(maxDelay, initialDelay * Math.pow(2, attempt - 1)) + Math.random() * 500;
      console.warn(`[RetryService] Attempt ${attempt} failed (Status: ${status || 'Unknown'}). Retrying in ${Math.round(delay)}ms...`);
      await new Promise(resolve => setTimeout(resolve, delay));
    }
  }
};
