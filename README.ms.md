[English](README.md) · [中文](README.zh-CN.md) · **Bahasa Melayu**

# Buku kenalan

Dua orang boleh berkongsi nama. Jika alamat e-mel yang sama dimasukkan semasa suntingan, aplikasi mengekalkan rekod asal. Cuba sendiri dengan tiga kenalan rekaan.

![Editor dengan rekod Kai dipilih](docs/editor.png)

Muat turun [ContactBook.java](ContactBook.java). Gunakan JDK 17 atau lebih baharu pada komputer. Arahan pertama membuka aplikasi dan arahan kedua menjalankan ujian automatik.

```sh
java ContactBook.java
java -Djava.awt.headless=true ContactBook.java --test
```

1. Pilih Kai. Tukar e-mel kepada `ADA@example.test` dan tekan **Save**. Amaran muncul dan rekod asal kekal.
2. Cuba `kai2@example.test`, simpan dan cari `kai2`. ID kekal sama.
3. Tekan **New** untuk menambah nama yang sama dengan e-mel lain. Pilih rekod dan tekan **Delete**. Anda boleh membatalkan tindakan itu.

Setiap rekod mempunyai ID tersendiri. Aplikasi menyemak e-mel tanpa membezakan huruf besar dan kecil sebelum menggantikan rekod. Semakan format tidak mengesahkan pemilikan e-mel. Ujian merangkumi suntingan yang ditolak, ID lama, nama yang sama dan carian. Dialog pengesahan pemadaman perlu disemak secara manual.

Contoh desktop ini dibina khusus untuk portfolio. Projek asal menggunakan servlet dan pangkalan data. Demo Swing ini hanya menggunakan memori dan memadamkan perubahan apabila ditutup. Gunakan data rekaan sahaja.
