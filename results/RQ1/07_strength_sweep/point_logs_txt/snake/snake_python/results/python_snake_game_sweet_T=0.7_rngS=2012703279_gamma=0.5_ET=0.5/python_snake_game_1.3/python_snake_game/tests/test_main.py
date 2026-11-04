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
    # Create food with a fixed grid size
    food = Food(grid_width=10, grid_height=10)
    
    # Store initial position
    original_position = food.position
    
    # Generate new food
    result = food.generate_food()
    
    # Verify generation was successful
    assert result == "success"
    
    # Verify new position is different (very unlikely to be the same)
    # Note: This test could theoretically fail with probability 1/100
    # But it's highly improbable in practice
    assert food.position != original_position
    
    # Verify position is within bounds
    x, y = food.position
    assert 0 <= x < 10
    assert 0 <= y < 10


def test_core_rule_collision_detection():
    """Test a basic core rule: collision detection."""
    # Create snake that will collide with itself
    # Head at (5,5) and body at (5,5) - this will cause collision
    initial_segments = [(5, 5), (4, 5), (3, 5), (5, 5)]
    snake = Snake(initial_segments)
    
    # Create food at a different position
    food = Food(grid_width=10, grid_height=10)
    
    # Create collision detector
    collision = Collision(snake, food)
    
    # Check for collision - should detect self-collision
    collision_detected = collision.check_collision()
    
    # Verify collision was detected
    assert collision_detected is True


def test_game_flow():
    """Test basic game flow functionality."""
    # Create a game instance
    game = Game(grid_width=10, grid_height=10)
    
    # Test that game runs without errors
    result = game.run_game()
    
    # Verify the game ran successfully
    assert result == "success"
    
    # Verify game state after running
    assert game._game_over is False


def test_main_function_integration():
    """Test integration of main function with game components."""
    # Mock the sys.exit to prevent actual exit during testing
    with patch('sys.exit') as mock_exit:
        # Mock the main function to avoid actual pygame initialization
        with patch('python_snake_game.game.Game') as mock_game_class:
            # Create a mock game instance
            mock_game_instance = mock_game_class.return_value
            mock_game_instance.run_game.return_value = "success"
            
            # Import and call main function
            from Main import main
            result = main()
            
            # Verify the main function returns success
            assert result == "success"
            
            # Verify sys.exit was called with correct code
            mock_exit.assert_called_once_with(0)


if __name__ == "__main__":
    # Run all tests if this file is executed directly
    test_runtime_wiring()
    test_core_rule_basic_movement()
    test_core_rule_food_generation()
    test_core_rule_collision_detection()
    test_game_flow()
    test_main_function_integration()
    print("All tests passed!")