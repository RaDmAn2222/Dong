package com.radman2222.dong.notifications

data class DongNotification(
    val title: String,
    val message: String
)

object NotificationMessages {

    val notifications = listOf(

        DongNotification(
            title = "Don't forget Dong",
            message = "You haven't tracked your recent expenses. Keep everything organized!"
        ),

        DongNotification(
            title = "Stay on top of spending",
            message = "Open Dong and see who paid, who owes, and keep everyone settled."
        ),

        DongNotification(
            title = "Your group is waiting",
            message = "Your friends are counting on you. Add your latest shared expenses."
        ),

        DongNotification(
            title = "Welcome back",
            message = "Track today's shared expenses in just a few taps with Dong."
        )
    )
}