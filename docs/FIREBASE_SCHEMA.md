# Cloud Firestore Schema

| Collection | Document ID | Key Fields |
|---|---|---|
| `users` | Firebase UID | `name`, `email`, `phone`, `bio`, `role` |
| `drops` | `DropItem.id` | `id`, `title`, `content`, `type`, `timestamp` |
| `relief_requests` | `ReliefRequest.id` | `id`, `requesterName`, `phone`, `location`, `category`, `urgency`, `details`, `status` |
| `relief_resources` | `ReliefResource.id` | `id`, `name`, `category`, `quantity`, `unit`, `location` |
| `volunteers` | `Volunteer.id` | `id`, `name`, `phone`, `zone`, `available` |
| `allocations` | `MaterialAllocation.id` | `id`, `resourceName`, `quantity`, `unit`, `assignedTo`, `destination`, `status` |
| `delivery_history` | Delivery ID | `id`, `destination`, `items`, `volunteer`, `date`, `status` |
