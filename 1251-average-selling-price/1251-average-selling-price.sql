# Write your MySQL query statement below

SELECT p.product_id,
IFNULL(ROUND(SUM(p.price*u.units)/SUM(u.units),2),0) AS average_price -- Calculate average, round to 2 decimals, and return 0 if NULL
FROM Prices AS p -- p is the alias for Prices table
LEFT JOIN UnitsSold AS u -- u is the alias for UnitsSold table
ON p.product_id=u.product_id -- Matches rows having the same product ID in both tables
AND u.purchase_date BETWEEN p.start_date AND p.end_date -- Check whether purchase date falls within the valid price period
GROUP BY p.product_id; -- Puts matching sales of the same product into one group-->This calculates a separate average for each product

/* Practical Approach:
Keep all products using LEFT JOIN
Match product IDs and valid purchase dates
Calculate weighted average selling price
Group sales by product ID
Return 0 when no sales exist
Round the average to 2 decimal places */