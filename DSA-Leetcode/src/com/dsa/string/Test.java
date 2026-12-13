package com.dsa.string;

public class Test {

	public static int countMissedDays(String[] data) {
		int missedDays = 0;
		int maxMissedDays = 0;
		int mpStreak = 0;
		boolean streakOn = false;
		
		int maxStreak = 0;
		
		for(String status : data) {
			if(status.equals("MP")) {
				mpStreak += 1;
				streakOn = true;
			}
			else if(status.equals("H") || status.equals("WO")) {
				if(mpStreak > 0) {
					missedDays += 1;
				}
			}
			else {
				if(mpStreak >= 15 && mpStreak > maxStreak) {
					maxStreak = mpStreak;
					maxMissedDays = missedDays;
				}
				streakOn = false;
				mpStreak = 0;
				missedDays = 0;
			}
			
			
		}
		
		if(streakOn && mpStreak >= 15) {
			maxStreak = mpStreak;
		}
		return 0;
	}
	
	public static int countMissedDays1(String[] data) {
	    int missedDays = 0;
	    int mpStreak = 0;
	    int tempMissed = 0;

	    int maxMissedDays = 0;
	    int maxMpStreak = 0;

	    for (String status : data) {
	        if (status.equals("MP")) {
	            mpStreak++;
	        } else if (status.equals("H") || status.equals("WO")) {
	            if (mpStreak > 0) {
	                tempMissed++;
	            }
	        } else {
	            // streak break: check if current is best
	            if (mpStreak >= 15 && mpStreak > maxMpStreak) {
	                maxMpStreak = mpStreak;
	                maxMissedDays = tempMissed;
	            }
	            // reset for next streak
	            mpStreak = 0;
	            tempMissed = 0;
	        }
	    }

	    // Final check in case streak ends at end of array
	    if (mpStreak >= 15 && mpStreak > maxMpStreak) {
	        maxMissedDays = tempMissed;
	    }

	    return maxMissedDays;
	}

	
	
	public static void main(String[] args) {
		
		
		String[] data1 = {"MP", "MP", "P", "MP", "MP","H","WO", "MP","MP","MP","MP","MP" ,"H","WO"};
		String[] data2 = {
			    "MP", "MP", "MP", "MP", "H", "MP", "MP", "WO", "MP", "MP",
			    "MP", "MP", "MP", "MP", "H", "MP", "MP", "MP", "MP", "MP",
			    "P", "P", "MP", "MP", "MP", "WO", "MP", "OD", "P", "CL"
			};
		System.out.println(countMissedDays1(data2));
		

	}

}
