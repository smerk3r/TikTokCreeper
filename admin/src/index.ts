export interface ServiceStatus {
  service: string;
  state: "online" | "offline" | "degraded";
  checkedAt: string;
}

export function formatStatus(status: ServiceStatus): string {
  return `${status.service}: ${status.state} (checked ${status.checkedAt})`;
}

// Admin dashboard entry point. Connect to authenticated admin APIs before
// exposing moderation or account-management actions.
