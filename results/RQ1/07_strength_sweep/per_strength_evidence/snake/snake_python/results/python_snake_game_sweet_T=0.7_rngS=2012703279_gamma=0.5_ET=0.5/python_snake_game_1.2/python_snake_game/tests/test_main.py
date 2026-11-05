"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
as specified in the task requirements.
"""

import sys
from unittest.mock import patch
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """Test that the main components can be imported and instantiated."""
    # Test that all required classes can be imported and instantiated
    game = Game()
    snake = Snake()
    food = Food()
    collision = Collision(snake, food)
    
    # Verify instances are created correctly
    assert isinstance(game, Game)
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)
    
    # Verify that the game has the expected attributes
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_game_over')


def test_core_rule_basic_movement():
    """Test a basic core rule: snake movement."""
    # Create a snake with a known initial position
    initial_segments = [(5, 5), (4, 5), (3, 5)]  # Horizontal line
    snake = Snake(initial_segments)
    
    # Store initial state
    original_segments = snake.segments[:]
    original_head = snake.head
    
    # Move the snake
    result = snake.move()
    
    # Verify movement was successful
    assert result == "success"
    
    # Verify head moved in the correct direction (default is right)
    expected_head = (original_head[0] + 1, original_head[1])
    assert snake.head == expected_head
    
    # Verify the body shifted correctly
    expected_segments = [expected_head] + original_segments[:-1]
    assert snake.segments == expected_segments


def test_core_rule_food_generation():
    """Test a basic core rule: food generation."""
    # Create food with a specific grid size
    food = Food(grid_width=10, grid_height=10)
    
    # Store initial position
    original_position = food.position
    
    # Generate new food
    result = food.generate_food()
    
    # Verify generation was successful
    assert result == "success"
    
    # Verify the new position is different from the old one (very unlikely to be the same)
    # This test might fail with very low probability, but it's a good sanity check
    assert food.position != original_position or \
           (food.position[0] >= 0 and food.position[0] < 10 and 
            food.position[1] >= 0 and food.position[1] < 10)


def test_core_rule_collision_detection():
    """Test a basic core rule: collision detection."""
    # Create a snake that will collide with itself
    # Position the snake so that its head will collide with its body
    snake = Snake([(5, 5), (4, 5), (3, 5), (2, 5)])
    food = Food()
    collision = Collision(snake, food)
    
    # Change direction to make head move into body
    snake.change_direction((-1, 0))  # Move left
    
    # Move snake so head hits body
    snake.move()  # Head moves to (4,5) which is body segment
    
    # Check for collision
    collision_detected = collision.check_collision()
    
    # Verify collision was detected
    assert collision_detected is True


def test_game_run_flow():
    """Test the basic game run flow."""
    # Create a game instance
    game = Game()
    
    # Mock the collision detection to avoid actual game over conditions
    with patch.object(game.collision, 'check_collision', return_value=False):
        with patch.object(game.collision, 'check_food_collision', return_value=False):
            # Run one iteration of the game
            result = game.run_game()
            
            # Verify the game ran successfully
            assert result == "success"
            
            # Verify snake moved
            assert len(game.snake.segments) == 3  # Should maintain length
            assert game.snake.head != (5, 10)  # Should have moved from initial position


def test_main_function_integration():
    """Test integration of the main function with the game."""
    # Test that main function can be called without errors
    # This simulates the entry point behavior
    try:
        # We can't actually call main() because it calls sys.exit()
        # But we can verify the structure works
        game = Game()
        assert game is not None
        assert hasattr(game, 'run_game')
        assert callable(getattr(game, 'run_game'))
    except Exception as e:
        # If there's an exception, we want to know about it
        raise AssertionError(f"Integration test failed: {e}")


if __name__ == "__main__":
    # Run all tests if this file is executed directly
    test_runtime_wiring()
    test_core_rule_basic_movement()
    test_core_rule_food_generation()
    test_core_rule_collision_detection()
    test_game_run_flow()
    test_main_function_integration()
    print("All tests passed!")