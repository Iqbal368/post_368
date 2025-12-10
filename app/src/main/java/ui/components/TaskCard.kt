@Composable
fun TaskCard(
    task: Task,
    onClick: () -> Unit,
    onCheckedChange: () -> Unit,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = task.isCompleted,
                onCheckedChange = { onCheckedChange() },
                colors = CheckboxDefaults.colors(checkedColor = PrimaryPurple)
            )
            Spacer(Modifier.width(16.dp))

            Column(Modifier.weight(1f)) {
                Text(
                    task.title,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = if (task.isCompleted) Color.Gray else Color.Black
                )
                if (task.description.isNotEmpty()) {
                    Text(task.description, fontSize = 14.sp, color = Color.Gray)
                }
            }

            if (task.deadline.isNotEmpty()) {
                Surface(color = LightPurple, shape = RoundedCornerShape(8.dp), modifier = Modifier.padding(end = 8.dp)) {
                    Text(
                        task.deadline,
                        color = PrimaryPurple,
                        fontSize = 12.sp,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }

            IconButton(onClick = onDelete) {
                Icon(Icons.Default.Delete, null, tint = RedDelete)
            }
        }
    }
}