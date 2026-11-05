"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the core modules can
be imported and used correctly without relying on the UI components.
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
    game = Game()
    assert isinstance(game, Game)


def test_snake_movement() -> None:
    """Test basic snake movement functionality."""
    # Create a snake at position (100, 100)
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Verify initial state
    assert snake.head == (100, 100)
    assert snake.length == 1
    
    # Move the snake right
    snake.change_direction((1, 0))
    snake.move()
    
    # Verify movement
    assert snake.head == (120, 100)
    assert snake.length == 1  # Length doesn't change with movement


def test_snake_growth() -> None:
    """Test snake growth when eating food."""
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Grow the snake
    snake.grow()
    
    # Verify growth
    assert snake.length == 2
    assert snake.head == (100, 100)


def test_food_generation() -> None:
    """Test food position generation."""
    # Create food in a 40x30 grid with 20px segments
    food = Food(grid_width=40, grid_height=30, segment_size=20)
    
    # Verify initial food position
    pos = food.get_position()
    assert isinstance(pos, tuple)
    assert len(pos) == 2
    assert pos[0] % 20 == 0  # Position should be multiple of segment size
    assert pos[1] % 20 == 0


def test_collision_detection() -> None:
    """Test basic collision detection logic."""
    # Create game components
    collision = Collision(grid_width=40, grid_height=30, segment_size=20)
    snake = Snake(initial_position=(100, 100), segment_size=20)
    food = Food(grid_width=40, grid_height=30, segment_size=20)
    
    # Test food collision (snake at same position as food)
    snake._segments = [(100, 100)]  # Set snake head to food position
    food.position = (100, 100)
    
    assert collision.check_food_collision(snake, food) is True
    
    # Test no food collision (snake at different position)
    snake._segments = [(120, 100)]
    food.position = (100, 100)
    
    assert collision.check_food_collision(snake, food) is False


def test_wall_collision() -> None:
    """Test wall collision detection."""
    collision = Collision(grid_width=40, grid_height=30, segment_size=20)
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Test no collision (within bounds)
    snake._segments = [(100, 100)]
    assert collision.check_wall_collision(snake) is False
    
    # Test collision (out of bounds left)
    snake._segments = [(-20, 100)]
    assert collision.check_wall_collision(snake) is True
    
    # Test collision (out of bounds right)
    snake._segments = [(800, 100)]  # 40 * 20 = 800
    assert collision.check_wall_collision(snake) is True


def test_self_collision() -> None:
    """Test self collision detection."""
    collision = Collision(grid_width=40, grid_height=30, segment_size=20)
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Test no collision (no body segments)
    assert collision.check_self_collision(snake) is False
    
    # Test collision (head collides with body)
    snake._segments = [(100, 100), (120, 100), (140, 100)]
    snake.direction = (1, 0)  # Moving right
    snake.move()  # Head moves to (120, 100)
    # Now head is at same position as second segment
    assert collision.check_self_collision(snake) is True


def test_game_initialization() -> None:
    """Test that Game can be initialized with default parameters."""
    game = Game()
    
    # Verify game components were created
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    
    # Verify default values
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.grid_width == 40
    assert game.grid_height == 30
    assert game.segment_size == 20
    assert game.score == 0
    assert game.game_over is False


@patch('pygame.init')
@patch('pygame.display.set_mode')
@patch('pygame.time.Clock')
def test_game_run_game(mock_clock, mock_display, mock_init) -> None:
    """Test that game can be run (mocked pygame calls)."""
    # Mock pygame objects
    mock_screen = MagicMock()
    mock_clock_instance = MagicMock()
    mock_display.return_value = mock_screen
    mock_clock.return_value = mock_clock_instance
    
    # Create game and try to run it
    game = Game()
    
    # Mock event handling to quit immediately
    with patch('pygame.event.get') as mock_events:
        mock_events.return_value = [MagicMock(type=pygame.QUIT)]
        
        # This should not raise an exception
        result = game.run_game()
        
        # Verify expected result
        assert result in ["quit", "game_over"]
        
        # Verify pygame was initialized
        mock_init.assert_called_once()
        
        # Verify display was set up
        mock_display.assert_called_once_with((800, 600))
        
        # Verify clock was created
        mock_clock.assert_called_once()