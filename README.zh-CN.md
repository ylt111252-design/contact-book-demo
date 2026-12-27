[English](README.md) · **中文** · [Bahasa Melayu](README.ms.md)

# 联系人管理

两位联系人可以重名。如果修改时误填了对方的邮箱，系统应保留原记录。这个 Java Swing 示例用三个虚构联系人演示这个过程。

![选中 Kai 后的编辑界面](docs/editor.png)

下载 [ContactBook.java](ContactBook.java)，在文件所在目录用桌面版 JDK 17 或更高版本运行。第一条命令打开界面，第二条命令运行自动测试。

```sh
java ContactBook.java
java -Djava.awt.headless=true ContactBook.java --test
```

1. 选中 Kai，把邮箱改成 `ADA@example.test`，点击 **Save**。界面会提示邮箱重复，表格里的记录保持原样。
2. 改成 `kai2@example.test` 再保存，搜索 `kai2`，可以看到原来的编号。
3. 点击 **New**，用另一邮箱新增一位同名联系人。选中记录，点击 **Delete** 后可以取消或确认。

程序用编号区分同名联系人，校验通过后才替换记录。邮箱比较忽略大小写，格式检查不能验证邮箱归属。自动测试覆盖重复修改、失效编号、同名、筛选和编辑表单。删除确认弹窗需手动检查。

这是为作品集另写的桌面示例。原课程项目使用 Servlet 和数据库。示例仅使用内存，关闭窗口后记录清空，无需配置服务器。请只使用虚构数据。
