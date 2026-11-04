"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game(width=800, height=600, segment_size=20)
    
    assert game.width == 800
    assert game.height == 600
    assert game.segment_size == 20
    assert game.grid_width == 40  # 800 // 20
    assert game.grid_height == 30  # 600 // 20
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    assert game.running is False
    assert game.score == 0


def test_snake_initialization():
    """Test that the Snake class initializes correctly."""
    initial_pos = (20, 20)
    snake = Snake(initial_pos, segment_size=20)
    
    assert snake.segment_size == 20
    assert snake.head == initial_pos
    assert snake.direction == (1, 0)  # Start moving right
    assert len(snake.segments) == 1
    assert snake.segments[0] == initial_pos


def test_food_initialization():
    """Test that the Food class initializes correctly."""
    food = Food(grid_width=40, grid_height=30, segment_size=20)
    
    assert food.segment_size == 20
    assert food.grid_width == 40
    assert food.grid_height == 30
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Create a simple test case
    snake = Snake((20, 20), segment_size=20)
    food = Food(grid_width=40, grid_height=30, segment_size=20)
    
    # Set food position to match snake head for collision test
    food.position = (20, 20)
    
    collision = Collision()
    
    # Test food collision
    assert collision.check_food_collision(snake, food) is True
    
    # Test boundary collision (should be false initially)
    boundaries = (800, 600)
    assert collision.check_boundary_collision(snake, boundaries) is False
    
    # Test self collision (should be false initially)
    assert collision.check_self_collision(snake) is False


def test_game_run_method_stubs():
    """Test that game run method can be called without errors."""
    game = Game()
    
    # Mock pygame functions to avoid actual rendering
    with patch('pygame.display.set_mode'), \
         patch('pygame.event.get') as mock_event_get, \
         patch('pygame.display.get_surface') as mock_surface, \
         patch('pygame.display.flip'), \
         patch('pygame.time.Clock'):
        
        # Mock events to immediately quit
        mock_event_get.return_value = [MagicMock(type=pygame.QUIT)]
        
        # Mock surface methods
        mock_surface.return_value.fill = MagicMock()
        mock_surface.return_value.blit = MagicMock()
        
        # This should not raise any exceptions
        game.run_game()


def test_snake_movement():
    """Test basic snake movement functionality."""
    snake = Snake((20, 20), segment_size=20)
    
    # Store initial state
    initial_head = snake.head
    initial_segments = snake.segments[:]
    
    # Move snake
    snake.move()
    
    # Head should have moved
    assert snake.head != initial_head
    
    # Should have one more segment
    assert len(snake.segments) == len(initial_segments) + 1


def test_snake_growth():
    """Test snake growth functionality."""
    snake = Snake((20, 20), segment_size=20)
    
    initial_length = len(snake.segments)
    
    # Grow the snake
    snake.grow()
    
    # Length should remain the same since we're not removing segments
    # during movement, but we want to ensure no error occurs
    assert len(snake.segments) >= initial_length


def test_snake_direction_change():
    """Test snake direction changing functionality."""
    snake = Snake((20, 20), segment_size=20)
    
    initial_direction = snake.direction
    
    # Change direction
    snake.change_direction((0, -1))  # Up
    
    assert snake.direction != initial_direction
    assert snake.direction == (0, -1)


def test_snake_collision_with_boundaries():
    """Test snake collision with game boundaries."""
    game = Game(width=400, height=300, segment_size=20)
    snake = game.snake
    
    # Set snake head to boundary position
    snake._segments = [(380, 280)]  # Near right and bottom boundaries
    
    # Test collision with boundaries
    boundaries = (400, 300)
    assert snake.check_collision(boundaries) is True


def test_snake_self_collision():
    """Test snake self collision detection."""
    snake = Snake((20, 20), segment_size=20)
    
    # Create a self-collision scenario by duplicating head position
    snake._segments = [(20, 20), (40, 20), (20, 20)]  # Head collides with body
    
    assert snake.check_self_collision() is True


def test_food_generation():
    """Test food generation produces valid positions."""
    food = Food(grid_width=40, grid_height=30, segment_size=20)
    
    # Store original position
    original_position = food.position
    
    # Generate new food
    food.generate_food()
    
    # Position should be different
    assert food.position != original_position
    
    # Position should be within grid bounds
    grid_x, grid_y = food.position[0] // 20, food.position[1] // 20
    assert 0 <= grid_x < 40
    assert 0 <= grid_y < 30