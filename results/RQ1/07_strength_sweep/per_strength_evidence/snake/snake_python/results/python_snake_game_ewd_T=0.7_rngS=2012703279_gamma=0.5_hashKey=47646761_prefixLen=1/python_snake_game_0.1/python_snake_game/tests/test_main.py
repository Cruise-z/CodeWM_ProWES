"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the game components
can be imported and instantiated correctly, and that basic game logic works.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_import_and_instantiation():
    """Test that the Game class can be imported and instantiated."""
    game = Game()
    assert isinstance(game, Game)
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20
    assert game.score == 0
    assert game.game_over is False


def test_snake_import_and_instantiation():
    """Test that the Snake class can be imported and instantiated."""
    initial_pos = (100, 100)
    snake = Snake(initial_pos)
    assert isinstance(snake, Snake)
    assert snake.segments[0] == initial_pos
    assert snake.direction == (1, 0)


def test_food_import_and_instantiation():
    """Test that the Food class can be imported and instantiated."""
    food = Food(40, 30)  # grid_width=40, grid_height=30
    assert isinstance(food, Food)
    assert food.grid_width == 40
    assert food.grid_height == 30
    assert food.segment_size == 20
    # Position should be randomized initially
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2


def test_collision_import_and_instantiation():
    """Test that the Collision class can be imported and instantiated."""
    collision = Collision(800, 600)
    assert isinstance(collision, Collision)
    assert collision.screen_width == 800
    assert collision.screen_height == 600
    assert collision.segment_size == 20


def test_snake_movement():
    """Test basic snake movement functionality."""
    initial_pos = (100, 100)
    snake = Snake(initial_pos)
    
    # Test initial state
    assert snake.get_head_position() == initial_pos
    assert snake.direction == (1, 0)  # Moving right
    
    # Move the snake
    snake.move()
    new_head_pos = snake.get_head_position()
    
    # Should have moved right by segment_size
    assert new_head_pos == (120, 100)


def test_snake_growth():
    """Test snake growth functionality when eating food."""
    initial_pos = (100, 100)
    snake = Snake(initial_pos)
    
    # Initial state
    initial_segments = len(snake.get_all_positions())
    
    # Grow the snake
    snake.grow()
    
    # Should have one more segment
    assert len(snake.get_all_positions()) == initial_segments + 1


def test_food_positioning():
    """Test food position generation."""
    food = Food(40, 30)
    
    # Store initial position
    initial_pos = food.get_position()
    
    # Randomize position
    food.randomize_position()
    
    # Position should have changed
    new_pos = food.get_position()
    assert new_pos != initial_pos


def test_collision_detection():
    """Test basic collision detection logic."""
    collision = Collision(800, 600)
    snake = Snake((100, 100))
    food = Food(40, 30, 20)
    
    # Test collision with food
    food.position = (100, 100)  # Same position as snake head
    head_pos = snake.get_head_position()
    food_pos = food.get_position()
    
    assert collision.check_collision(head_pos, food_pos) is True
    
    # Test boundary collision (head at edge)
    boundary_pos = (-10, 100)  # Outside left boundary
    assert collision.check_boundary_collision(boundary_pos) is True
    
    # Test self collision
    body_positions = [(120, 100), (140, 100)]
    head_pos = (120, 100)  # Same as first body segment
    assert collision.check_self_collision(head_pos, body_positions) is True


def test_game_initialization():
    """Test that game initializes with correct components."""
    game = Game()
    
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    assert game.score == 0
    assert game.game_over is False


@patch('pygame.init')
@patch('pygame.display.set_mode')
@patch('pygame.time.Clock')
@patch('pygame.event.get')
@patch('pygame.display.flip')
@patch('pygame.quit')
def test_run_game_basic(mock_quit, mock_flip, mock_get, mock_clock, 
                       mock_set_mode, mock_init):
    """Test basic game run functionality without actual rendering."""
    # Setup mocks
    mock_get.return_value = [
        MagicMock(type=pygame.QUIT)
    ]
    mock_set_mode.return_value = MagicMock()
    mock_clock.return_value = MagicMock()
    
    game = Game()
    
    # Mock the drawing operations to avoid actual pygame rendering
    with patch('pygame.draw.rect'):
        result = game.run_game()
    
    # Should return "Game Over" due to quit event
    assert result == "Game Over"
    mock_init.assert_called_once()
    mock_quit.assert_called_once()