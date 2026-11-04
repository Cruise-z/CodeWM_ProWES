"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
as specified in the task requirements.
"""

import sys
from unittest.mock import patch
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """Test that the main modules can be imported and instantiated correctly."""
    # Test that all required classes can be imported and instantiated
    try:
        # Test Game instantiation
        game = Game()
        assert isinstance(game, Game)
        
        # Test Snake instantiation
        snake = Snake()
        assert isinstance(snake, Snake)
        
        # Test Food instantiation
        food = Food(20, 15)
        assert isinstance(food, Food)
        
        # Test Collision instantiation
        collision = Collision(20, 15)
        assert isinstance(collision, Collision)
        
        # Verify that the game has the expected attributes
        assert hasattr(game, 'snake')
        assert hasattr(game, 'food')
        assert hasattr(game, 'collision')
        assert hasattr(game, 'score')
        assert hasattr(game, 'game_over')
        
        # Verify that the snake, food, and collision objects are properly assigned
        assert isinstance(game.snake, Snake)
        assert isinstance(game.food, Food)
        assert isinstance(game.collision, Collision)
        
        print("Runtime wiring test passed")
    except Exception as e:
        print(f"Runtime wiring test failed: {e}")
        raise


def test_core_rule_food_generation():
    """Test one small core rule: food generation doesn't collide with snake."""
    # Create a simple game scenario
    game = Game(10, 10)
    
    # Set up a snake at a known position
    game.snake = Snake([(5, 5), (4, 5), (3, 5)])
    
    # Store original food position
    original_food_pos = game.food.get_position()
    
    # Generate new food that shouldn't collide with snake
    game.food.generate_food(game.snake.get_body_positions())
    
    # Check that the new food position is not on the snake
    new_food_pos = game.food.get_position()
    snake_positions = game.snake.get_body_positions()
    
    assert new_food_pos not in snake_positions, \
        f"Generated food position {new_food_pos} collides with snake at {snake_positions}"
    
    # Verify food was actually generated (different position)
    assert original_food_pos != new_food_pos, \
        "Food was not regenerated - positions are identical"
    
    print("Core rule test (food generation) passed")


def test_core_rule_collision_detection():
    """Test another small core rule: collision detection with walls."""
    # Create a game with a small grid
    game = Game(5, 5)
    
    # Move snake to hit the wall
    game.snake = Snake([(4, 2)])  # Head at right edge
    game.snake.change_direction((1, 0))  # Move right
    
    # Move snake to hit wall
    game.snake.move()
    
    # Check collision
    collision_result = game.collision.check_collision(game.snake, game.food)
    
    # Should detect wall collision
    assert collision_result == "wall", \
        f"Expected wall collision, but got {collision_result}"
    
    print("Core rule test (wall collision) passed")


def test_game_run_function():
    """Test that the game run function executes without error."""
    game = Game()
    
    # Mock the game loop to avoid actual pygame dependency
    with patch.object(game.snake, 'move') as mock_move:
        with patch.object(game.collision, 'check_collision') as mock_check_collision:
            with patch.object(game.snake, 'grow') as mock_grow:
                with patch.object(game.food, 'generate_food') as mock_generate_food:
                    # Set up mock returns
                    mock_check_collision.return_value = "none"
                    
                    # Call run_game
                    result = game.run_game()
                    
                    # Verify the function executed and returned a string
                    assert isinstance(result, str)
                    assert len(result) > 0
                    
                    # Verify that the expected methods were called
                    mock_move.assert_called_once()
                    mock_check_collision.assert_called_once()
                    mock_grow.assert_not_called()
                    mock_generate_food.assert_not_called()
    
    print("Game run function test passed")


if __name__ == "__main__":
    # Run all tests
    try:
        test_runtime_wiring()
        test_core_rule_food_generation()
        test_core_rule_collision_detection()
        test_game_run_function()
        print("All protocol-level tests passed!")
        sys.exit(0)
    except Exception as e:
        print(f"Test failed with error: {e}")
        sys.exit(1)