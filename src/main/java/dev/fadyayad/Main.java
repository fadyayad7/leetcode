package dev.fadyayad;

import java.util.List;

/*
* Amazon Prime Video has movies in the category 'comedy' or 'drama'.
Determine the earliest time you can finish at least one movie from each category. The release schedule and durations of the movies are provided.
• You can start watching a movie at the time it is released or later.
• If you begin a movie at time t, it ends at time t+ duration.
• If a movie ends at time t+ duration, the second movie can start at that time, t+ duration, or later.
• The movies can be watched in any order.
Example
comedyReleaseTime = [1, 4]
comedyDuration = (3, 2]
dramaReleaseTime = (5, 2]
dramaDuration = (2, 2]
Duration and release times are aligned by index.
Two of the best ways to finish watching one movie from each category at the earliest time are as follows:
• Start watching comedy movie at time t= 1 and until t= 1 + 3 = 4.
Then, watch the drama movie from time t= 4to t=4 + 2 = 6.
• Start watching drama movie at time t=2 and until t=2+2 = 4. Then,
watch the comedy movie from time t = 4to t=4 + 2 = 6.
The earliest finish time and also the answer is 6.
SERTEEKE
*
* Examples that are sub-optimal include:
• Start watching a comedy movie at time t=4 and until t=4+2 = 6.
Then, watch the drama movie from time t to t=6 + 2=8.
• Start watching a comedy movie at time t = 1 and until t = 1 + 3 = 4.
Then, watch the drama movie from time t= 5to t =5+2=7.
Function Description
Complete the function minimumTimeSpent in the editor below.
minimumTimeSpent has the following parameters: int comedyRelease Time[n]: release times int comedyDuration[n]: durations int dramaReleaseTime[m]: release times int dramaDuration[m]: durations
Returns
int: the earliest time you can finish watching two movies
Constraints
• 1≤n, m ≤ 105
• 1 ≤ comedyReleaseTime[i], comedyDuration(i], dramaReleaseTime[i],
dramaDuration(i] ≤ 106
*
* */
public class Main {

    public static int minimumTimeSpent(List<Integer> comedyReleaseTime, List<Integer> comedyDuration,
                                       List<Integer> dramaReleaseTime, List<Integer> dramaDuration) {


        return 0;
    }

    public static void main(String[] args) {

    }
}