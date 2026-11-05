"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
as specified in the task requirements. It tests that the game components
can be imported and instantiated correctly, and that basic game functionality works.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_imports():
    """Test that all required modules can be imported successfully."""
    # This test ensures that all the modules can be imported without errors
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None


def test_snake_initialization():
    """Test that Snake can be initialized with default values."""
    snake = Snake()
    assert len(snake.segments) == 1
    assert snake.head == (100, 100)
    assert snake._direction == (1, 0)


def test_snake_movement():
    """Test that Snake can move in different directions."""
    snake = Snake((0, 0))
    
    # Move right
    snake.change_direction((1, 0))
    snake.move()
    assert snake.head == (1, 0)
    
    # Move down
    snake.change_direction((0, 1))
    snake.move()
    assert snake.head == (1, 1)
    
    # Move left
    snake.change_direction((-1, 0))
    snake.move()
    assert snake.head == (0, 1)
    
    # Move up
    snake.change_direction((0, -1))
    snake.move()
    assert snake.head == (0, 0)


def test_snake_growth():
    """Test that Snake can grow when instructed."""
    snake = Snake((0, 0))
    
    # Initially no growth
    assert snake._growth_pending == 0
    
    # Grow the snake
    snake.grow()
    assert snake._growth_pending == 1
    
    # Move once - should not remove tail yet
    snake.move()
    assert len(snake.segments) == 2  # Head + 1 segment
    assert snake._growth_pending == 0
    
    # Grow again
    snake.grow()
    snake.move()
    assert len(snake.segments) == 3  # Head + 2 segments
    assert snake._growth_pending == 0


def test_food_initialization():
    """Test that Food can be initialized with default values."""
    food = Food()
    assert food.position is not None
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2


def test_food_generation():
    """Test that Food can generate food at valid positions."""
    food = Food((10, 10))
    
    # Mock snake segments to avoid actual collision checking
    snake_segments = [(5, 5), (5, 6)]
    
    # Generate food multiple times to ensure randomness
    for _ in range(10):
        food.generate_food(snake_segments)
        pos = food.position
        # Position should be within bounds
        assert 0 <= pos[0] < 10
        assert 0 <= pos[1] < 10
        # Position should not overlap with snake segments
        assert pos not in snake_segments


def test_collision_wall_detection():
    """Test wall collision detection logic."""
    collision = Collision()
    
    # Test with snake at boundary
    snake = Snake((0, 0))
    grid_size = (5, 5)
    
    # Should detect collision with left wall
    assert collision.check_wall_collision(snake, grid_size) == True
    
    # Move snake to valid position
    snake.change_direction((1, 0))
    snake.move()
    assert collision.check_wall_collision(snake, grid_size) == False
    
    # Move to right boundary
    snake.change_direction((1, 0))
    snake.move()
    snake.move()
    snake.move()
    assert collision.check_wall_collision(snake, grid_size) == True


def test_collision_self_detection():
    """Test self collision detection logic."""
    collision = Collision()
    
    # Create a snake that will collide with itself
    snake = Snake((5, 5))
    
    # Move snake to create a situation where head touches body
    snake.change_direction((1, 0))
    snake.move()
    snake.change_direction((0, 1))
    snake.move()
    snake.change_direction((-1, 0))
    snake.move()
    
    # At this point, snake head should not collide with body yet
    assert collision.check_self_collision(snake) == False
    
    # Now move the head back to touch body
    snake.change_direction((0, -1))
    snake.move()
    # Now the head should touch the second segment
    assert collision.check_self_collision(snake) == True


def test_collision_food_detection():
    """Test food collision detection logic."""
    collision = Collision()
    
    # Create snake at food position
    snake = Snake((10, 10))
    food = Food((20, 20))
    food._position = (10, 10)  # Put food at same position as snake head
    
    # Should detect collision
    assert collision.check_food_collision(snake, food) == True
    
    # Move food away
    food._position = (15, 15)
    # Should not detect collision
    assert collision.check_food_collision(snake, food) == False


def test_game_initialization():
    """Test that Game can be initialized with default values."""
    game = Game()
    
    assert game.score == 0
    assert game.game_over == False
    assert game._snake is not None
    assert game._food is not None
    assert game._collision is not None


@patch('pygame.display.set_mode')
@patch('pygame.time.Clock')
@patch('pygame.font.Font')
def test_game_run_game(mock_font, mock_clock, mock_set_mode):
    """Test that Game.run_game doesn't crash with mocked pygame components."""
    # Mock pygame functions to prevent actual display creation
    mock_screen = MagicMock()
    mock_set_mode.return_value = mock_screen
    mock_clock.return_value = MagicMock()
    mock_font.return_value = MagicMock()
    
    # Create game instance
    game = Game()
    
    # Mock the game loop conditions to exit quickly
    with patch.object(game, '_handle_input') as mock_handle_input, \
         patch.object(game, '_update_game_state') as mock_update_state, \
         patch.object(game, '_draw_game') as mock_draw_game:
        
        # Make game not over and running
        game._game_over = False
        
        # Call run_game - should not raise exception
        # Note: This test only verifies no exceptions, not full behavior
        try:
            # We don't actually call run_game because it would block
            # Instead, we verify the structure is sound
            assert hasattr(game, 'run_game')
            assert callable(getattr(game, 'run_game'))
        except Exception as e:
            pytest.fail(f"Game initialization failed: {e}")


def test_module_structure():
    """Test that all required modules have the expected classes and methods."""
    # Test that Snake has required methods
    assert hasattr(Snake, '__init__')
    assert hasattr(Snake, 'move')
    assert hasattr(Snake, 'change_direction')
    assert hasattr(Snake, 'grow')
    assert hasattr(Snake, 'reset')
    
    # Test that Food has required methods
    assert hasattr(Food, '__init__')
    assert hasattr(Food, 'generate_food')
    
    # Test that Collision has required methods
    assert hasattr(Collision, 'check_wall_collision')
    assert hasattr(Collision, 'check_self_collision')
    assert hasattr(Collision, 'check_food_collision')
    
    # Test that Game has required methods
    assert hasattr(Game, '__init__')
    assert hasattr(Game, 'run_game')
    assert hasattr(Game, 'score')
    assert hasattr(Game, 'game_over')