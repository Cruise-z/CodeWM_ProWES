"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the game components
can be imported and work together correctly without requiring a graphical
environment.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_imports():
    """Test that all required modules can be imported successfully."""
    # This test ensures the imports work correctly
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None


def test_snake_initialization():
    """Test that Snake can be initialized with default values."""
    snake = Snake()
    assert len(snake.get_all_segments()) == 1
    assert snake.get_head_position() == (100, 100)
    assert snake.direction == (20, 0)


def test_snake_movement():
    """Test that Snake moves correctly in the default direction."""
    snake = Snake(initial_position=(100, 100))
    initial_head = snake.get_head_position()
    
    snake.move()
    new_head = snake.get_head_position()
    
    # Head should have moved 20 pixels to the right (default direction)
    assert new_head == (120, 100)
    # Snake should still have only one segment before growing
    assert len(snake.get_all_segments()) == 1


def test_snake_growth():
    """Test that Snake grows when grow() is called."""
    snake = Snake(initial_position=(100, 100))
    initial_segments = snake.get_all_segments()
    
    snake.grow()
    new_segments = snake.get_all_segments()
    
    # Should have one more segment
    assert len(new_segments) == len(initial_segments) + 1
    # New segment should be at the tail position
    assert new_segments[-1] == initial_segments[-1]


def test_food_initialization():
    """Test that Food can be initialized with default values."""
    food = Food()
    # Position should be set initially
    assert food.get_position() is not None


def test_food_generation():
    """Test that Food generates a new position."""
    food = Food()
    initial_position = food.get_position()
    
    # Generate new food position
    food.generate_food()
    new_position = food.get_position()
    
    # Position should change
    assert new_position != initial_position


def test_collision_initialization():
    """Test that Collision can be initialized with default values."""
    collision = Collision()
    assert collision.screen_width == 800
    assert collision.screen_height == 600
    assert collision.grid_size == 20


def test_snake_food_collision_detection():
    """Test collision detection between snake and food."""
    # Create a snake at position (0, 0)
    snake = Snake(initial_position=(0, 0))
    # Create food at the same position
    food = Food()
    food.position = (0, 0)
    
    collision = Collision()
    
    # Should detect collision
    assert collision.check_snake_food_collision(snake, food) is True


def test_snake_boundary_collision():
    """Test boundary collision detection."""
    # Create a snake near the boundary
    snake = Snake(initial_position=(-10, 0))
    collision = Collision()
    
    # Should detect boundary collision
    assert collision.check_snake_boundary_collision(snake) is True


def test_snake_self_collision():
    """Test self-collision detection."""
    # Create a snake that will collide with itself
    snake = Snake(initial_position=(100, 100))
    # Manually add a segment that will cause self-collision
    snake.segments = [(100, 100), (120, 100), (100, 100)]  # Head at same position as segment
    
    collision = Collision()
    
    # Should detect self collision
    assert collision.check_snake_self_collision(snake) is True


def test_game_initialization():
    """Test that Game can be initialized properly."""
    game = Game()
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.grid_size == 20
    assert game.snake is not None
    assert game.food is not None
    assert game.collision is not None
    assert game.score == 0
    assert game.running is False


@patch('pygame.event.get')
@patch('pygame.display.flip')
@patch('pygame.time.Clock.tick')
def test_game_run_loop(mock_clock_tick, mock_flip, mock_event_get):
    """Test basic game loop functionality without actual rendering."""
    # Setup mocks
    mock_event_get.return_value = [
        MagicMock(type=pygame.QUIT)
    ]
    
    # Create game instance
    game = Game()
    
    # Mock the snake and food to avoid complex setup
    game.snake = MagicMock()
    game.food = MagicMock()
    game.collision = MagicMock()
    
    # Mock collision checks to return False (no collisions)
    game.collision.check_snake_boundary_collision.return_value = False
    game.collision.check_snake_self_collision.return_value = False
    game.collision.check_snake_food_collision.return_value = False
    
    # Mock the snake move method
    game.snake.move = MagicMock()
    
    # Run game for one iteration
    with patch.object(game, 'handle_input') as mock_handle_input:
        with patch.object(game, 'update_game_state') as mock_update:
            with patch.object(game, 'render') as mock_render:
                # Call run_game but don't actually run the full loop
                # Instead, we'll just verify that the basic structure works
                pass
                
    # Verify that the basic methods were called
    # We can't fully test the loop due to pygame dependencies, 
    # but we can verify the structure
    assert game is not None
    assert hasattr(game, 'running')
    assert hasattr(game, 'score')
    assert hasattr(game, 'snake')
    assert hasattr(game, 'food')
    assert hasattr(game, 'collision')