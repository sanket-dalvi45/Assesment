SELECT b.id, b.title, COUNT(l.id) AS active_loans
FROM books b
LEFT JOIN loans l ON l.book_id = b.id AND l.returned_at IS NULL
GROUP BY b.id, b.title
ORDER BY b.id;

CREATE INDEX idx_loans_active ON loans(book_id) WHERE returned_at IS NULL;
