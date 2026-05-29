// Generated from grammar/HomeScript.g4 by ANTLR 4.13.2

    package generated;

import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link HomeScriptParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface HomeScriptVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link HomeScriptParser#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(HomeScriptParser.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link HomeScriptParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatement(HomeScriptParser.StatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link HomeScriptParser#assignment}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignment(HomeScriptParser.AssignmentContext ctx);
	/**
	 * Visit a parse tree produced by {@link HomeScriptParser#actionCall}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitActionCall(HomeScriptParser.ActionCallContext ctx);
	/**
	 * Visit a parse tree produced by {@link HomeScriptParser#ifStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIfStatement(HomeScriptParser.IfStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link HomeScriptParser#condition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCondition(HomeScriptParser.ConditionContext ctx);
	/**
	 * Visit a parse tree produced by {@link HomeScriptParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpression(HomeScriptParser.ExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link HomeScriptParser#op}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOp(HomeScriptParser.OpContext ctx);
}