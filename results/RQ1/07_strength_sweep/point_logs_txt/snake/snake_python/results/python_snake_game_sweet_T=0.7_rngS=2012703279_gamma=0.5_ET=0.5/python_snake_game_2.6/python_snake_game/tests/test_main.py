"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import sys
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """Test that the main components can be imported and instantiated."""
    # Test that all required classes can be imported and instantiated
    try:
        # Test Game instantiation
        game = Game()
        
        # Test Snake instantiation
        snake = Snake()
        
        # Test Food instantiation
        food = Food()
        
        # Test Collision instantiation
        collision = Collision()
        
        # Verify that the game has the expected attributes
        assert hasattr(game, '_snake')
        assert hasattr(game, '_food')
        assert hasattr(game, '_collision')
        assert hasattr(game, '_game_over')
        assert hasattr(game, '_score')
        
        # Verify that the snake has the expected attributes
        assert hasattr(snake, '_segments')
        assert hasattr(snake, '_direction')
        
        # Verify that the food has the expected attributes
        assert hasattr(food, '_grid_width')
        assert hasattr(food, '_grid_height')
        assert hasattr(food, '_position')
        
        # Verify that the collision has the expected attributes
        assert hasattr(collision, '_grid_width')
        assert hasattr(collision, '_grid_height')
        
        # Test that the game components are properly linked
        assert isinstance(game._snake, Snake)
        assert isinstance(game._food, Food)
        assert isinstance(game._collision, Collision)
        
        # Test basic functionality of each component
        # Test snake movement
        original_direction = snake.get_direction()
        snake.set_direction((0, 1))
        new_direction = snake.get_direction()
        assert new_direction == (0, 1)
        
        # Test food generation
        original_position = food.position
        food.respawn()
        new_position = food.position
        assert original_position != new_position or new_position == (0, 0)  # At least one position changed
        
        # Test collision detection (simple case)
        # Create a simple snake and food scenario
        test_snake = Snake([(5, 5)])
        test_food = Food()
        test_food._position = (5, 5)  # Place food at snake head
        collision_check = collision.check_collision(test_snake, test_food)
        assert collision_check is True
        
        # Test wall collision (simple case)
        wall_snake = Snake([(20, 5)])  # Head at right boundary
        wall_collision = collision.check_wall_collision(wall_snake)
        assert wall_collision is True
        
        # Test self collision (simple case)
        self_collision_snake = Snake([(5, 5), (4, 5), (5, 5)])  # Head collides with body
        self_collision = collision.check_self_collision(self_collision_snake)
        assert self_collision is True
        
        # Test game over condition
        game_over_snake = Snake([(20, 5)])  # Head at right boundary
        game_over = collision.check_game_over(game_over_snake)
        assert game_over is True
        
        # Test that the game's score property works
        assert game.score == 0
        
        # Test that the game's game_over property works
        assert game.game_over is False
        
        # Test that the game's run_game method exists
        assert hasattr(game, 'run_game')
        
    except Exception as e:
        raise AssertionError(f"Runtime wiring test failed: {e}")


def test_core_rule():
    """Test one small core rule: snake movement and growth."""
    # Test snake movement
    snake = Snake([(5, 10), (4, 10), (3, 10)])  # Horizontal snake
    initial_segments = snake.segments[:]
    
    # Move right
    snake.move((1, 0))
    expected_new_head = (6, 10)
    actual_new_head = snake.head
    assert actual_new_head == expected_new_head, f"Expected head at {expected_new_head}, got {actual_new_head}"
    
    # Check that segments were updated correctly
    expected_segments = [(6, 10), (5, 10), (4, 10)]
    actual_segments = snake.segments
    assert actual_segments == expected_segments, f"Expected segments {expected_segments}, got {actual_segments}"
    
    # Test snake growth
    initial_length = len(snake.segments)
    snake.grow()
    final_length = len(snake.segments)
    
    # After growth, snake should have one more segment
    assert final_length == initial_length + 1, f"Expected length {initial_length + 1}, got {final_length}"
    
    # Test direction change
    original_direction = snake.get_direction()
    snake.set_direction((0, -1))  # Change to up
    new_direction = snake.get_direction()
    assert new_direction == (0, -1), f"Expected direction (0, -1), got {new_direction}"
    
    # Test that 180-degree turn is prevented
    snake.set_direction((0, 1))  # Try to go down (opposite of up)
    after_180_direction = snake.get_direction()
    assert after_180_direction == (0, -1), f"Direction should remain unchanged after 180-degree turn, got {after_180_direction}"
    
    # Test snake reset
    original_position = snake.segments[:]
    snake.reset([(1, 1), (2, 1), (3, 1)])
    reset_position = snake.segments[:]
    expected_reset_position = [(1, 1), (2, 1), (3, 1)]
    assert reset_position == expected_reset_position, f"Expected reset position {expected_reset_position}, got {reset_position}"
    
    # Test that the reset also resets direction
    reset_direction = snake.get_direction()
    assert reset_direction == (1, 0), f"Expected reset direction (1, 0), got {reset_direction}"


if __name__ == "__main__":
    # Run the tests
    try:
        test_runtime_wiring()
        print("Runtime wiring test passed")
        
        test_core_rule()
        print("Core rule test passed")
        
        print("All tests passed!")
        sys.exit(0)
    except Exception as e:
        print(f"Test failed: {e}")
        sys.exit(1)