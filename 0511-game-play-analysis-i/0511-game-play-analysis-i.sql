# Write your MySQL query statement below
# Write your MySQL query statement below
SELECT player_id, 
MIN(event_date) first_login
FROM Activity 
Group by player_id
