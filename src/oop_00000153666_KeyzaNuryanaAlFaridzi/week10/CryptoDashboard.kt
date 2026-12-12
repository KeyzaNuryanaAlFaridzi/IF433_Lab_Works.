package oop_00000153666_KeyzaNuryanaAlFaridzi.week10

fun main() {
    val coinRepo = WalletRepository<Coin>()

    coinRepo.add(Coin("BTC", 0.5))
    coinRepo.add(Coin("ETH", 4.2))
    coinRepo.add(Coin("USDT", 1500.0))

    val response = ApiResponse("200 OK", coinRepo.getAll())

    println("=== CRYPTO DASHBOARD ===")
    println("Status: ${response.status}")
    response.data.forEach { coin ->
        println("Koin: ${coin.name} | Saldo: ${coin.balance}")
    }

    val txRepo = WalletRepository<Transaction>()
    txRepo.add(Transaction("TX-001", 250.0))
    txRepo.add(Transaction("TX-002", 1200.5))

    println("\n=== VERIFIKASI REPOSITORY ===")
    val btcFound = coinRepo.findByName("BTC") { it.name }
    println("Hasil cari BTC: $btcFound")

    println("\n=== DAFTAR TRANSAKSI ===")
    txRepo.getAll().forEach { tx ->
        println("ID: ${tx.id} | Jumlah: ${tx.amount}")
    }
}
}