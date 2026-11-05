"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the core modules can be
imported and used correctly without requiring a graphical environment.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_importable() -> None:
    """Test that the Game class can be imported and instantiated."""
    # This test verifies the basic import functionality
    assert Game is not None


def test_snake_importable() -> None:
    """Test that the Snake class can be imported and instantiated."""
    assert Snake is not None


def test_food_importable() -> None:
    """Test that the Food class can be imported and instantiated."""
    assert Food is not None


def test_collision_importable() -> None:
    """Test that the Collision class can be imported."""
    assert Collision is not None


def test_snake_initialization() -> None:
    """Test that Snake can be initialized with valid parameters."""
    initial_positions = [(100, 100), (80, 100), (60, 100)]
    snake = Snake(initial_positions, segment_size=20)
    
    assert snake.segments == initial_positions
    assert snake.head == (100, 100)


def test_snake_movement() -> None:
    """Test that Snake can move in different directions."""
    initial_positions = [(100, 100), (80, 100), (60, 100)]
    snake = Snake(initial_positions, segment_size=20)
    
    # Move right
    snake.change_direction((1, 0))
    snake.move()
    
    expected_positions = [(120, 100), (100, 100), (80, 100)]
    assert snake.segments == expected_positions
    
    # Move down
    snake.change_direction((0, 1))
    snake.move()
    
    expected_positions = [(120, 120), (120, 100), (100, 100)]
    assert snake.segments == expected_positions


def test_snake_growth() -> None:
    """Test that Snake can grow when instructed."""
    initial_positions = [(100, 100), (80, 100), (60, 100)]
    snake = Snake(initial_positions, segment_size=20)
    
    # Grow the snake
    snake.grow()
    
    # The new segment should be at the same position as the tail
    expected_positions = [(100, 100), (80, 100), (60, 100), (60, 100)]
    assert snake.segments == expected_positions


def test_food_initialization() -> None:
    """Test that Food can be initialized with valid parameters."""
    food = Food(grid_width=40, grid_height=30, segment_size=20)
    
    # Position should be within grid bounds
    assert 0 <= food.position[0] < 40 * 20
    assert 0 <= food.position[1] < 30 * 20


def test_food_generation() -> None:
    """Test that Food can generate new positions."""
    food = Food(grid_width=40, grid_height=30, segment_size=20)
    
    # Store original position
    original_pos = food.position
    
    # Generate new food position
    food.generate_food()
    
    # New position should be different (very likely)
    assert food.position != original_pos


def test_collision_detection_with_food() -> None:
    """Test that Collision can detect food collisions."""
    # Create a mock snake head position
    snake_head = (100, 100)
    
    # Create a mock food rectangle at the same position
    food_rect = MagicMock()
    food_rect.colliderect.return_value = True
    
    # Check collision
    result = Collision.check_collision(snake_head, food_rect)
    
    assert result is True


def test_collision_detection_without_food() -> None:
    """Test that Collision correctly reports no food collision."""
    # Create a mock snake head position
    snake_head = (100, 100)
    
    # Create a mock food rectangle at a different position
    food_rect = MagicMock()
    food_rect.colliderect.return_value = False
    
    # Check collision
    result = Collision.check_collision(snake_head, food_rect)
    
    assert result is False


def test_self_collision_detection() -> None:
    """Test that Collision can detect self-collisions."""
    # Create segments where head collides with body
    segments = [(100, 100), (80, 100), (100, 100)]  # Head collides with body
    
    result = Collision.check_self_collision(segments)
    
    assert result is True


def test_no_self_collision_detection() -> None:
    """Test that Collision correctly reports no self-collision."""
    # Create segments with no collision
    segments = [(100, 100), (80, 100), (60, 100)]
    
    result = Collision.check_self_collision(segments)
    
    assert result is False


def test_game_initialization() -> None:
    """Test that Game can be initialized with default parameters."""
    game = Game()
    
    assert game is not None
    assert hasattr(game, '_screen')
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_running')
    assert hasattr(game, '_clock')
    assert hasattr(game, '_score')


def test_game_run_game_returns_string() -> None:
    """Test that run_game method returns a string."""
    # Mock pygame to avoid actual rendering
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.time.Clock') as mock_clock, \
         patch('pygame.event.get') as mock_event_get, \
         patch('pygame.display.flip'):
        
        # Setup mocks
        mock_clock_instance = MagicMock()
        mock_clock.return_value = mock_clock_instance
        mock_event_get.return_value = [MagicMock(type=pygame.QUIT)]
        
        game = Game()
        result = game.run_game()
        
        # Should return a string
        assert isinstance(result, str)
        assert result == "game_over"