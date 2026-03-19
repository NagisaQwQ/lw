<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="订单标题" prop="title">
        <el-input
          v-model="queryParams.title"
          placeholder="请输入订单标题"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="游戏名称" prop="game">
        <el-select v-model="queryParams.game" placeholder="游戏名称" clearable style="width: 240px">
          <el-option v-for="dict in dict.type.game_name" :key="dict.value" :label="dict.label" :value="dict.value" />
        </el-select>
      </el-form-item>
      <el-form-item label="游戏区服" prop="area">
        <el-input
          v-model="queryParams.area"
          placeholder="请输入游戏区服"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="订单状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请输入订单状态" clearable>
          <el-option v-for="dict in dict.type.order_status" :key="dict.value" :label="dict.label" :value="dict.value" />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['order:manage:add']"
        >新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['order:manage:remove']"
        >删除</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="ordersList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="订单标题" align="center" prop="title" />
      <el-table-column label="游戏名称" align="center" prop="game" :formatter="gameFormatter" />
      <el-table-column label="游戏区服" align="center" prop="area" />
      <el-table-column label="服务项目" align="center" prop="serviceItemName" />
      <el-table-column label="订单价格（元）" align="center" prop="amount" />
      <el-table-column label="代练保证金（元）" align="center" prop="deposit" />
      <el-table-column label="代练时限（小时）" align="center" prop="timeLimit" />
      <el-table-column label="接单人" align="center" prop="orderUserName" />
      <el-table-column label="创建时间" align="center" prop="gmtCreate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.gmtCreate, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="接单时间" align="center" prop="confirmTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.confirmTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="代练完成时间" align="center" prop="finishTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.finishTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="订单状态" align="center" prop="status" :formatter="statusFormatter"/>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            v-if="scope.row.status === 1"
            size="mini"
            type="text"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['order:manage:edit']"
          >修改</el-button>
          <el-button
            v-if="scope.row.status > 1"
            size="mini"
            type="text"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['order:manage:list']"
          >查看</el-button>
          <el-button
            v-if="scope.row.status === 1"
            size="mini"
            type="text"
            @click="handleDelete(scope.row)"
            v-hasPermi="['order:manage:remove']"
          >删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    
    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 添加或修改订单对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="订单标题" prop="title">
          <el-input v-model="form.title" type="textarea" :disabled="isFormDisabled"/>
        </el-form-item>
        <el-form-item label="游戏名称" prop="game">
          <el-select v-model="form.game" placeholder="请选择" :disabled="isFormDisabled">
            <el-option
              v-for="dict in dict.type.game_name"
                :key="dict.value" 
                :label="dict.label" 
                :value="Number(dict.value)">
            </el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="游戏区服" prop="area">
          <el-input v-model="form.area" placeholder="请输入游戏区服" :disabled="isFormDisabled"/>
        </el-form-item>
        <el-form-item label="选择服务项目" prop="serviceItemId">
          <el-select v-model="form.serviceItemId" placeholder="请选择" :disabled="isFormDisabled">
            <el-option
              v-for="item in manageOptions" 
              :key="item.id"
              :label="item.title"
              :value="item.id">
            </el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="订单价格" prop="amount">
          <el-input v-model="form.amount" placeholder="请输入订单价格" :disabled="isFormDisabled">
            <span slot="suffix" style="margin-right: 5px; line-height: 40px;">元</span>
          </el-input>
        </el-form-item>
        <el-form-item label="代练保证金" prop="deposit">
          <el-input v-model="form.deposit" placeholder="请输入代练保证金" :disabled="isFormDisabled">
            <span slot="suffix" style="margin-right: 5px; line-height: 40px;">元</span>
          </el-input>
        </el-form-item>
        <el-form-item label="代练时限" prop="timeLimit">
          <el-input v-model="form.timeLimit" placeholder="请输入代练时限" :disabled="isFormDisabled">
            <span slot="suffix" style="margin-right: 5px; line-height: 40px;">小时</span>
          </el-input>
        </el-form-item>
        <el-form-item label="代练要求" prop="remark">
          <el-input v-model="form.remark" type="textarea" placeholder="请输入内容" :disabled="isFormDisabled"/>
        </el-form-item>
        <el-form-item label="联系人" prop="contactName">
          <el-input v-model="form.contactName" placeholder="请输入联系人" :disabled="isFormDisabled"/>
        </el-form-item>
        <el-form-item label="联系人电话" prop="contactMobile">
          <el-input v-model="form.contactMobile" placeholder="请输入联系人电话" :disabled="isFormDisabled"/>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button v-if="!isFormDisabled" type="primary" @click="submitForm">确 定</el-button>
        <el-button v-if="form.status == 3" type="primary" @click="endOrder">订单结束</el-button>
        <el-button v-if="!isFormDisabled" @click="cancel">取 消</el-button>
        <el-button v-if="isFormDisabled" @click="cancel">关 闭</el-button>
      </div>
    </el-dialog>

  </div>
</template>

<script>

import { listOrders, getOrders, delOrders, addOrders, updateOrders, endOrders } from "@/api/order/manage/orders"
import { listItem } from "@/api/system/item"

export default {
  name: "Orders",
  dicts: ['order_status', 'game_name'],
  data() {
    return {
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 订单表格数据
      ordersList: [],
      // 服务项目数据
      manageOptions: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        title: null,
        game: null,
        area: null,
        amount: null,
        deposit: null,
        timeLimit: null,
        contactName: null,
        contactMobile: null,
        feature: null,
        gmtCreate: null,
        gmtModify: null,
        deleted: null,
        status: null
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        title: [
          { required: true, message: "订单标题不能为空", trigger: "blur" }
        ],
        game: [
          { required: true, message: "游戏名称不能为空", trigger: "blur" }
        ],
        area: [
          { required: true, message: "游戏区服不能为空", trigger: "blur" }
        ],
        amount: [
          { required: true, message: "订单价格不能为空", trigger: "blur" }
        ],
        deposit: [
          { required: true, message: "代练保证金不能为空", trigger: "blur" }
        ],
        timeLimit: [
          { required: true, message: "代练时限不能为空", trigger: "blur" }
        ],
        remark: [
          { required: true, message: "代练要求不能为空", trigger: "blur" }
        ],
        serviceItemId: [
          { required: true, message: "服务项目不能为空", trigger: "blur" }
        ],
      }
    }
  },
  created() {
    this.getList(),
    this.getManageList()
  },
  computed: {
    // 判断当前表单是否应该禁用
    isFormDisabled() {
      return this.form.status > 1; 
    }
  },
  methods: {
    statusFormatter(row, column, cellValue) {
      const target = this.dict.type.order_status.find(item => item.value == cellValue);
      return target ? target.label : cellValue;
    },
    gameFormatter(row, column, cellValue) {
      const target = this.dict.type.game_name.find(item => item.value == cellValue);
      return target ? target.label : cellValue;
    },
    // 获取下拉框数据
    getManageList() {
      this.loading = true
      listItem().then(response => {
        this.manageOptions = response.rows
      })
    },
    /** 查询订单列表 */
    getList() {
      this.loading = true
      listOrders(this.queryParams).then(response => {
        this.ordersList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    // 取消按钮
    cancel() {
      this.open = false
      this.reset()
    },
    // 表单重置
    reset() {
      this.form = {
        id: null,
        title: null,
        game: null,
        area: null,
        amount: null,
        deposit: null,
        timeLimit: null,
        remark: null,
        contactName: null,
        contactMobile: null,
        feature: null,
        gmtCreate: null,
        gmtModify: null,
        deleted: null,
        status: null,
        serviceItemId: null
      }
      this.resetForm("form")
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm("queryForm")
      this.handleQuery()
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.id)
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset()
      this.open = true
      this.title = "添加订单"
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset()
      const id = row.id || this.ids
      getOrders(id).then(response => {
        this.form = response.data
        this.open = true
        this.title = "修改订单"
      })
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateOrders(this.form).then(response => {
              this.$modal.msgSuccess("修改成功")
              this.open = false
              this.getList()
            })
          } else {
            addOrders(this.form).then(response => {
              this.$modal.msgSuccess("新增成功")
              this.open = false
              this.getList()
            })
          }
        }
      })
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids
      this.$modal.confirm('是否确认删除订单编号为"' + ids + '"的数据项？').then(function() {
        return delOrders(ids)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('system/orders/export', {
        ...this.queryParams
      }, `orders_${new Date().getTime()}.xlsx`)
    },
    endOrder() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          endOrders(this.form).then(response => {
              this.$modal.msgSuccess("结束成功")
              this.open = false
              this.getList()
            })
        }
      })
    }
  }
}
</script>
