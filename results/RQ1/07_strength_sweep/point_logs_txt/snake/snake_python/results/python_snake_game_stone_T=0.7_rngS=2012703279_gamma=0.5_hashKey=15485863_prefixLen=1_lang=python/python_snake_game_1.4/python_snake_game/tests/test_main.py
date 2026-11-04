"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the core modules can
be imported and work together correctly without requiring a graphical
environment.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_imports():
    """Test that all core modules can be imported successfully."""
    # This test ensures the imports work correctly
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None


def test_snake_initialization():
    """Test that Snake initializes correctly with default values."""
    snake = Snake(initial_position=(100, 100))
    
    assert snake.segment_size == 20
    assert snake.segments == [(100, 100)]
    assert snake.direction == (1, 0)
    assert snake.grow_pending == 0


def test_snake_movement():
    """Test that Snake moves correctly in the default direction."""
    snake = Snake(initial_position=(100, 100))
    
    # Move the snake
    snake.move()
    
    # Head should have moved right by segment_size
    assert snake.segments[0] == (120, 100)
    # Tail should have been removed
    assert len(snake.segments) == 1


def test_snake_growth():
    """Test that Snake grows when grow() is called."""
    snake = Snake(initial_position=(100, 100))
    
    # Grow the snake
    snake.grow()
    
    # Move the snake - this should now add a segment
    snake.move()
    
    # Should have two segments now
    assert len(snake.segments) == 2
    # The new head should be at the previous head position
    assert snake.segments[0] == (120, 100)


def test_snake_direction_change():
    """Test that Snake changes direction correctly."""
    snake = Snake(initial_position=(100, 100))
    
    # Change direction to up
    snake.change_direction((0, -1))
    
    # Move the snake
    snake.move()
    
    # Head should have moved up by segment_size
    assert snake.segments[0] == (100, 80)


def test_snake_no_180_turn():
    """Test that Snake cannot turn 180 degrees."""
    snake = Snake(initial_position=(100, 100))
    
    # Try to reverse direction (should not work)
    snake.change_direction((1, 0))  # Already going right
    snake.change_direction((-1, 0))  # Trying to go left (180 degree turn)
    
    # Direction should remain the same
    assert snake.direction == (1, 0)


def test_food_initialization():
    """Test that Food initializes correctly."""
    food = Food(grid_width=40, grid_height=30)
    
    assert food.grid_width == 40
    assert food.grid_height == 30
    assert food.segment_size == 20
    # Position should be within valid range
    assert 0 <= food.position[0] < 40 * 20
    assert 0 <= food.position[1] < 30 * 20


def test_food_generation():
    """Test that Food generates new positions."""
    food = Food(grid_width=10, grid_height=10)
    
    # Store original position
    old_position = food.position
    
    # Generate new food
    food.generate_food()
    
    # New position should be different (very likely)
    assert food.position != old_position


def test_collision_initialization():
    """Test that Collision initializes correctly."""
    collision = Collision(grid_width=40, grid_height=30)
    
    assert collision.grid_width == 40
    assert collision.grid_height == 30
    assert collision.segment_size == 20


def test_food_collision_detection():
    """Test that food collision detection works correctly."""
    snake = Snake(initial_position=(100, 100))
    food = Food(grid_width=40, grid_height=30)
    # Position food at snake's head
    food.position = (100, 100)
    collision = Collision(grid_width=40, grid_height=30)
    
    # Should detect collision
    assert collision.check_food_collision(snake, food) is True


def test_wall_collision_detection():
    """Test that wall collision detection works correctly."""
    snake = Snake(initial_position=(-10, 100))  # Head outside left boundary
    collision = Collision(grid_width=40, grid_height=30)
    
    # Should detect collision
    assert collision.check_wall_collision(snake) is True


def test_self_collision_detection():
    """Test that self collision detection works correctly."""
    snake = Snake(initial_position=(100, 100))
    # Create a self collision by adding same position twice
    snake.segments.append((100, 100))
    collision = Collision(grid_width=40, grid_height=30)
    
    # Should detect self collision
    assert collision.check_self_collision(snake) is True


def test_game_initialization():
    """Test that Game initializes correctly."""
    game = Game(screen_width=800, screen_height=600, grid_width=40, grid_height=30)
    
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.grid_width == 40
    assert game.grid_height == 30
    assert game.segment_size == 20
    assert game.running is False
    assert game.score == 0
    assert game.game_over is False


@patch('pygame.event.get')
@patch('pygame.display.flip')
@patch('pygame.time.Clock.tick')
def test_game_run(mock_clock_tick, mock_flip, mock_event_get):
    """Test that Game can run without errors (headless test)."""
    # Mock pygame events to avoid actual window creation
    mock_event_get.return_value = [MagicMock(type=pygame.QUIT)]
    
    # Mock clock.tick to prevent actual delay
    mock_clock_tick.return_value = None
    
    # Mock display.flip to prevent actual rendering
    mock_flip.return_value = None
    
    # Create game instance
    game = Game(screen_width=800, screen_height=600, grid_width=40, grid_height=30)
    
    # Test running the game (this should not raise exceptions)
    result = game.run_game()
    
    # Should return success message
    assert result == "Game ended successfully"


def test_game_restart():
    """Test that Game can restart correctly."""
    game = Game(screen_width=800, screen_height=600, grid_width=40, grid_height=30)
    
    # Simulate some game state
    game.score = 50
    game.game_over = True
    
    # Restart game
    game.restart_game()
    
    # State should be reset
    assert game.score == 0
    assert game.game_over is False
    assert game.snake.segments == [(400, 300)]  # Default center position
    # Food position will be different due to random generation
    assert game.food.position != (0, 0)  # Just check it's not the initial value


if __name__ == "__main__":
    pytest.main([__file__])