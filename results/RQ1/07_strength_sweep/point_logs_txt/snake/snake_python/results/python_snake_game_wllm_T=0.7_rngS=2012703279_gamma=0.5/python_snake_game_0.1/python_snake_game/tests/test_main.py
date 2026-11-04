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
    """Test that all game modules can be imported successfully."""
    # This test ensures the imports work correctly
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None


def test_snake_initialization():
    """Test that Snake can be initialized with default parameters."""
    snake = Snake((100, 100))
    assert snake.head == (100, 100)
    assert snake.is_alive is True
    assert len(snake.segments) == 1


def test_snake_movement():
    """Test that Snake can move in different directions."""
    snake = Snake((100, 100))
    
    # Move right
    snake.change_direction((1, 0))
    snake.move()
    assert snake.head == (120, 100)
    
    # Move down
    snake.change_direction((0, 1))
    snake.move()
    assert snake.head == (120, 120)
    
    # Move left
    snake.change_direction((-1, 0))
    snake.move()
    assert snake.head == (100, 120)


def test_snake_growth():
    """Test that Snake can grow when instructed."""
    snake = Snake((100, 100))
    
    # Initial state
    assert len(snake.segments) == 1
    
    # Grow the snake
    snake.grow()
    assert len(snake.segments) == 2
    
    # Grow again
    snake.grow()
    assert len(snake.segments) == 3


def test_food_generation():
    """Test that Food can generate valid positions."""
    food = Food()
    
    # Generate food with empty snake
    food.generate_food([])
    assert food.is_eaten is False
    assert food.position is not None


def test_food_generation_no_overlap():
    """Test that Food avoids overlapping with snake segments."""
    food = Food()
    snake_segments = [(100, 100), (120, 100)]
    
    # Generate food that won't overlap
    food.generate_food(snake_segments)
    
    # The generated position should not be in snake segments
    assert food.position not in snake_segments


def test_collision_detection():
    """Test that Collision can detect various collision scenarios."""
    collision = Collision()
    
    # Test head collision
    head = (100, 100)
    segments = [(100, 100), (120, 100)]
    result = collision.check_collision(head, segments, (200, 200))
    assert result["head_collision"] is True
    
    # Test no head collision
    head = (100, 100)
    segments = [(120, 100), (140, 100)]
    result = collision.check_collision(head, segments, (200, 200))
    assert result["head_collision"] is False
    
    # Test boundary collision
    head = (-10, 100)
    segments = [(100, 100)]
    result = collision.check_collision(head, segments, (200, 200))
    assert result["boundary_collision"] is True
    
    # Test food collision
    head = (100, 100)
    segments = [(100, 100)]
    food_pos = (100, 100)
    result = collision.check_collision(head, segments, food_pos)
    assert result["food_collision"] is True


def test_game_initialization():
    """Test that Game can be initialized with default parameters."""
    game = Game()
    assert game is not None
    assert game._screen_width == 800
    assert game._screen_height == 600
    assert game._segment_size == 20
    assert game._score == 0
    assert game._game_over is False


@patch('pygame.init')
@patch('pygame.event.get')
@patch('pygame.display.flip')
@patch('pygame.time.Clock')
def test_game_run(mock_clock, mock_flip, mock_event_get, mock_pygame_init):
    """Test that Game can run without errors (headless)."""
    # Mock pygame functions to avoid actual graphics calls
    mock_event_get.return_value = [
        MagicMock(type=pygame.QUIT)
    ]
    mock_clock.return_value.tick.return_value = None
    
    # Create game instance
    game = Game()
    
    # Mock the render and update methods to avoid actual drawing
    with patch.object(game, '_render'), \
         patch.object(game, '_update'):
        
        # Try to run the game (this should not raise an exception)
        result = game.run_game()
        
        # Should return "lose" since we quit immediately
        assert result == "lose"


def test_game_update_with_collision():
    """Test game update logic with collision handling."""
    game = Game()
    
    # Mock the snake to be dead
    with patch.object(game._snake, 'is_alive', False):
        game._update()
        assert game._game_over is True


def test_game_update_with_food_collision():
    """Test game update logic with food collision."""
    game = Game()
    
    # Mock snake to have a head at food position
    with patch.object(game._snake, 'head', (100, 100)), \
         patch.object(game._snake, 'segments', [(100, 100)]), \
         patch.object(game._food, 'position', (100, 100)), \
         patch.object(game._food, 'is_eaten', False), \
         patch.object(game._collision, 'check_collision') as mock_collision:
        
        mock_collision.return_value = {
            "head_collision": False,
            "food_collision": True,
            "boundary_collision": False
        }
        
        # Store original snake segments
        original_segments = len(game._snake.segments)
        
        # Call update
        game._update()
        
        # Snake should have grown
        assert len(game._snake.segments) == original_segments + 1
        # Score should increase
        assert game._score == 10
        # Food should be marked as eaten
        assert game._food.is_eaten is True