"use strict";

Liferay.Loader.define("chatbot-view-web@1.0.0/lib/components/ChatFooter", ['module', 'exports', 'require', 'chatbot-view-web$react'], function (module, exports, require) {
  var define = undefined;
  var global = window;
  {
    function _typeof(o) {
      "@babel/helpers - typeof";
      return _typeof = "function" == typeof Symbol && "symbol" == typeof Symbol.iterator ? function (o) {
        return typeof o;
      } : function (o) {
        return o && "function" == typeof Symbol && o.constructor === Symbol && o !== Symbol.prototype ? "symbol" : typeof o;
      }, _typeof(o);
    }
    Object.defineProperty(exports, "__esModule", {
      value: true
    });
    exports["default"] = void 0;
    var _react = _interopRequireWildcard(require("chatbot-view-web$react"));
    function _getRequireWildcardCache(e) {
      if ("function" != typeof WeakMap) return null;var r = new WeakMap(),
          t = new WeakMap();return (_getRequireWildcardCache = function _getRequireWildcardCache(e) {
        return e ? t : r;
      })(e);
    }
    function _interopRequireWildcard(e, r) {
      if (!r && e && e.__esModule) return e;if (null === e || "object" != _typeof(e) && "function" != typeof e) return { "default": e };var t = _getRequireWildcardCache(r);if (t && t.has(e)) return t.get(e);var n = { __proto__: null },
          a = Object.defineProperty && Object.getOwnPropertyDescriptor;for (var u in e) if ("default" !== u && {}.hasOwnProperty.call(e, u)) {
        var i = a ? Object.getOwnPropertyDescriptor(e, u) : null;i && (i.get || i.set) ? Object.defineProperty(n, u, i) : n[u] = e[u];
      }return n["default"] = e, t && t.set(e, n), n;
    }
    function _classCallCheck(instance, Constructor) {
      if (!(instance instanceof Constructor)) {
        throw new TypeError("Cannot call a class as a function");
      }
    }
    function _defineProperties(target, props) {
      for (var i = 0; i < props.length; i++) {
        var descriptor = props[i];descriptor.enumerable = descriptor.enumerable || false;descriptor.configurable = true;if ("value" in descriptor) descriptor.writable = true;Object.defineProperty(target, _toPropertyKey(descriptor.key), descriptor);
      }
    }
    function _createClass(Constructor, protoProps, staticProps) {
      if (protoProps) _defineProperties(Constructor.prototype, protoProps);if (staticProps) _defineProperties(Constructor, staticProps);Object.defineProperty(Constructor, "prototype", { writable: false });return Constructor;
    }
    function _toPropertyKey(t) {
      var i = _toPrimitive(t, "string");return "symbol" == _typeof(i) ? i : i + "";
    }
    function _toPrimitive(t, r) {
      if ("object" != _typeof(t) || !t) return t;var e = t[Symbol.toPrimitive];if (void 0 !== e) {
        var i = e.call(t, r || "default");if ("object" != _typeof(i)) return i;throw new TypeError("@@toPrimitive must return a primitive value.");
      }return ("string" === r ? String : Number)(t);
    }
    function _callSuper(t, o, e) {
      return o = _getPrototypeOf(o), _possibleConstructorReturn(t, _isNativeReflectConstruct() ? Reflect.construct(o, e || [], _getPrototypeOf(t).constructor) : o.apply(t, e));
    }
    function _possibleConstructorReturn(self, call) {
      if (call && (_typeof(call) === "object" || typeof call === "function")) {
        return call;
      } else if (call !== void 0) {
        throw new TypeError("Derived constructors may only return object or undefined");
      }return _assertThisInitialized(self);
    }
    function _assertThisInitialized(self) {
      if (self === void 0) {
        throw new ReferenceError("this hasn't been initialised - super() hasn't been called");
      }return self;
    }
    function _isNativeReflectConstruct() {
      try {
        var t = !Boolean.prototype.valueOf.call(Reflect.construct(Boolean, [], function () {}));
      } catch (t) {}return (_isNativeReflectConstruct = function _isNativeReflectConstruct() {
        return !!t;
      })();
    }
    function _getPrototypeOf(o) {
      _getPrototypeOf = Object.setPrototypeOf ? Object.getPrototypeOf.bind() : function _getPrototypeOf(o) {
        return o.__proto__ || Object.getPrototypeOf(o);
      };return _getPrototypeOf(o);
    }
    function _inherits(subClass, superClass) {
      if (typeof superClass !== "function" && superClass !== null) {
        throw new TypeError("Super expression must either be null or a function");
      }subClass.prototype = Object.create(superClass && superClass.prototype, { constructor: { value: subClass, writable: true, configurable: true } });Object.defineProperty(subClass, "prototype", { writable: false });if (superClass) _setPrototypeOf(subClass, superClass);
    }
    function _setPrototypeOf(o, p) {
      _setPrototypeOf = Object.setPrototypeOf ? Object.setPrototypeOf.bind() : function _setPrototypeOf(o, p) {
        o.__proto__ = p;return o;
      };return _setPrototypeOf(o, p);
    }
    var ChatFooter = exports["default"] = /*#__PURE__*/function (_Component) {
      function ChatFooter() {
        var _this;
        _classCallCheck(this, ChatFooter);
        _this = _callSuper(this, ChatFooter);
        _this.state = {
          userInput: ''
        };
        return _this;
      }
      _inherits(ChatFooter, _Component);
      return _createClass(ChatFooter, [{
        key: "sendMessage",
        value: function sendMessage() {
          if (event.keyCode && event.keyCode != 13) return;
          if (!event.keyCode || event.keyCode == 13 && !event.shiftKey) {
            event.preventDefault();
            var userInput = this.state.userInput.trim();
            if (userInput == '') {
              alert(Liferay.Language.get("please-enter-the-content"));
              this.setState({
                userInput: ''
              });
              return;
            }
            this.props.sendMessage(userInput);
            this.setState({
              userInput: ''
            });
          }

          //	    if (userInput.trim() !== '') {
          //	        const chatArea = document.getElementById('chatArea');
          //	        const message = document.createElement('p');
          //			message.classList.add('bg-primary-bl');
          //			message.classList.add('text-white');
          //			message.classList.add('small');
          //			message.classList.add('p-2');
          //			message.classList.add('me-3');
          //			message.classList.add('mb-1');
          //			message.classList.add('rounded-3');
          //	        message.innerText = `${userInput}`;
          //	        chatArea.appendChild(message);
          //	        document.getElementById('exampleFormControlInput1').value = '';
          //	    }
        }
      }, {
        key: "changeUserInput",
        value: function changeUserInput() {
          var userInput = event.target.value;
          this.setState({
            userInput: userInput
          });
        }
      }, {
        key: "render",
        value: function render() {
          var _this2 = this;
          return (/*#__PURE__*/_react["default"].createElement("div", {
              className: "card-footer text-muted d-flex justify-content-start align-items-center p-2"
            }, /*#__PURE__*/_react["default"].createElement("textarea", {
              className: "form-control form-control-lg",
              onKeyDown: function onKeyDown() {
                return _this2.sendMessage();
              },
              onChange: function onChange() {
                return _this2.changeUserInput();
              },
              placeholder: Liferay.Language.get('enter-your-short-question-here'),
              value: this.state.userInput,
              style: {
                fontSize: "0.875rem",
                marginRight: "5px"
              }
            }), /*#__PURE__*/_react["default"].createElement("button", {
              id: "sendMessage",
              className: "btn btn-primary btn-sm",
              "data-mdb-ripple-color": "dark",
              onClick: function onClick() {
                return _this2.sendMessage();
              }
            }, /*#__PURE__*/_react["default"].createElement("i", {
              className: "icon-location-arrow"
            })))
          );
        }
      }]);
    }(_react.Component);
    //# sourceMappingURL=ChatFooter.js.map
  }
});
//# sourceMappingURL=ChatFooter.js.map