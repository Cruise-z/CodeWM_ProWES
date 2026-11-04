"""
Protocol-level test for the Python Snake Game.

This test ensures the basic runtime wiring and one small core rule work correctly.
It tests the integration between the main entry point and the core game components.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    # Arrange
    screen_width = 800
    screen_height = 600
    segment_size = 20
    
    # Act
    game = Game(screen_width, screen_height, segment_size)
    
    # Assert
    assert game.screen_width == screen_width
    assert game.screen_height == screen_height
    assert game.segment_size == segment_size
    assert game.grid_width == screen_width // segment_size
    assert game.grid_height == screen_height // segment_size
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert not game.running
    assert hasattr(game, 'clock')


def test_snake_initialization():
    """Test that the Snake class initializes correctly."""
    # Arrange
    initial_position = (20, 20)
    segment_size = 20
    
    # Act
    snake = Snake(initial_position, segment_size)
    
    # Assert
    assert snake.segment_size == segment_size
    assert snake.head == initial_position
    assert snake.length == 1
    assert snake.direction == (1, 0)  # Start moving right


def test_food_initialization():
    """Test that the Food class initializes correctly."""
    # Arrange
    grid_width = 40
    grid_height = 30
    segment_size = 20
    
    # Act
    food = Food(grid_width, grid_height, segment_size)
    
    # Assert
    assert food.segment_size == segment_size
    assert food.grid_width == grid_width
    assert food.grid_height == grid_height
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    assert food.position[0] % segment_size == 0
    assert food.position[1] % segment_size == 0


def test_collision_detection():
    """Test that collision detection works correctly."""
    # Arrange
    snake = Snake((40, 40), 20)
    food = Food(40, 30, 20)
    food.position = (40, 40)  # Place food where snake head is
    
    # Act & Assert
    assert Collision.check_collision(snake, food) == True
    
    # Move snake away from food
    snake.move()
    assert Collision.check_collision(snake, food) == False


def test_self_collision_detection():
    """Test that self collision detection works correctly."""
    # Arrange
    snake = Snake((20, 20), 20)
    
    # Act - Make snake collide with itself by moving into its own body
    # First, grow the snake to have a body
    snake.grow()
    snake.move()  # Move to create a body segment
    
    # Now move head into body segment
    snake.change_direction((1, 0))
    snake.move()
    
    # Assert
    assert Collision.check_self_collision(snake) == True


def test_game_loop_integration():
    """Test basic integration of game components."""
    # Arrange
    game = Game(800, 600, 20)
    
    # Act - Test a few game steps
    original_head = game.snake.head
    game.update_game_state()
    
    # Assert - Snake moved
    assert game.snake.head != original_head
    
    # Test food generation
    original_food_pos = game.food.position
    game.update_game_state()  # This should trigger food generation if collision occurs
    # Note: We can't easily test food generation without mocking or complex setup
    # But we can at least verify the food object exists and has a position
    assert isinstance(game.food.position, tuple)
    assert len(game.food.position) == 2


def test_runtime_wiring():
    """Test that the runtime entry point can be imported and run."""
    # This test verifies that the imports work correctly
    # and the basic structure allows for runtime execution
    
    # Arrange
    import sys
    from unittest.mock import patch
    
    # Act & Assert - Verify that we can import all required modules
    try:
        from python_snake_game import game, snake, food, collision
        assert game is not None
        assert snake is not None
        assert food is not None
        assert collision is not None
    except ImportError as e:
        pytest.fail(f"Failed to import game modules: {e}")
    
    # Test that we can instantiate the main classes
    try:
        game_instance = Game()
        snake_instance = Snake((0, 0))
        food_instance = Food(40, 30)
        collision_instance = Collision()
        
        # Verify they're properly instantiated
        assert isinstance(game_instance, Game)
        assert isinstance(snake_instance, Snake)
        assert isinstance(food_instance, Food)
        assert isinstance(collision_instance, Collision)
    except Exception as e:
        pytest.fail(f"Failed to instantiate game components: {e}")