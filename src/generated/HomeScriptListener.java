// Generated from grammar/HomeScript.g4 by ANTLR 4.13.2
package generated;
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link HomeScriptParser}.
 */
public interface HomeScriptListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link HomeScriptParser#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(HomeScriptParser.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link HomeScriptParser#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(HomeScriptParser.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link HomeScriptParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterStatement(HomeScriptParser.StatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link HomeScriptParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitStatement(HomeScriptParser.StatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link HomeScriptParser#assignment}.
	 * @param ctx the parse tree
	 */
	void enterAssignment(HomeScriptParser.AssignmentContext ctx);
	/**
	 * Exit a parse tree produced by {@link HomeScriptParser#assignment}.
	 * @param ctx the parse tree
	 */
	void exitAssignment(HomeScriptParser.AssignmentContext ctx);
	/**
	 * Enter a parse tree produced by {@link HomeScriptParser#actionCall}.
	 * @param ctx the parse tree
	 */
	void enterActionCall(HomeScriptParser.ActionCallContext ctx);
	/**
	 * Exit a parse tree produced by {@link HomeScriptParser#actionCall}.
	 * @param ctx the parse tree
	 */
	void exitActionCall(HomeScriptParser.ActionCallContext ctx);
	/**
	 * Enter a parse tree produced by {@link HomeScriptParser#ifStatement}.
	 * @param ctx the parse tree
	 */
	void enterIfStatement(HomeScriptParser.IfStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link HomeScriptParser#ifStatement}.
	 * @param ctx the parse tree
	 */
	void exitIfStatement(HomeScriptParser.IfStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link HomeScriptParser#condition}.
	 * @param ctx the parse tree
	 */
	void enterCondition(HomeScriptParser.ConditionContext ctx);
	/**
	 * Exit a parse tree produced by {@link HomeScriptParser#condition}.
	 * @param ctx the parse tree
	 */
	void exitCondition(HomeScriptParser.ConditionContext ctx);
	/**
	 * Enter a parse tree produced by {@link HomeScriptParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExpression(HomeScriptParser.ExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link HomeScriptParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExpression(HomeScriptParser.ExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link HomeScriptParser#op}.
	 * @param ctx the parse tree
	 */
	void enterOp(HomeScriptParser.OpContext ctx);
	/**
	 * Exit a parse tree produced by {@link HomeScriptParser#op}.
	 * @param ctx the parse tree
	 */
	void exitOp(HomeScriptParser.OpContext ctx);
}