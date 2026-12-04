sigma <- list(
  a = matrix(c(4, 3, 3, 9), nrow = 2),
  b = matrix(c(1, 0.8, 0.8, 1), nrow = 2)
)

for (sname in names(sigma)) {
  print(paste("Macierz", sname))
  d <- sigma[[sname]]

  wariancje <- diag(d)
  kowariancja <- d[!diag(nrow(d))]
  kowariancja <- kowariancja[1]
  p <- kowariancja / sqrt(wariancje[1] * wariancje[2])
  m_kowariancji <- matrix(
    seq(1, 1, length.out = nrow(d) * ncol(d)),
    nrow = nrow(d)
  )
  m_kowariancji[row(m_kowariancji) != col(m_kowariancji)] <- p

  print(
    data.frame(
      c("Var(X)", "Var(Y)", "Współczynnik korelacji"),
      c(rbind(wariancje), p),
      fix.empty.names = FALSE
    )
  )
  print("Macierz korelacji (X,Y)")
  print(m_kowariancji)
}
