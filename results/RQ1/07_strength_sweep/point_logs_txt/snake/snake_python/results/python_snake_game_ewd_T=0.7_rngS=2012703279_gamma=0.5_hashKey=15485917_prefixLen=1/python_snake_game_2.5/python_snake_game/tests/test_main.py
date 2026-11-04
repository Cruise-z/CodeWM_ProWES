"""
Protocol-level test for the Snake game.

This test ensures the basic runtime wiring and one small core rule work correctly.
It tests the integration between the main entry point and core game components.
"""

import pygame
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game()
    
    assert game.score == 0
    assert game.game_over is False
    assert game._grid_width == 20
    assert game._grid_height == 15
    assert game._game_speed == 100


def test_snake_initialization():
    """Test that the Snake class initializes correctly."""
    initial_pos = (10, 7)
    snake = Snake(initial_pos, 3)
    
    assert snake.head == initial_pos
    assert len(snake.body) == 3
    assert snake._direction == (1, 0)  # Should start moving right


def test_food_initialization():
    """Test that the Food class initializes correctly."""
    food = Food(20, 15)
    
    assert food.position[0] >= 0
    assert food.position[0] < 20
    assert food.position[1] >= 0
    assert food.position[1] < 15


def test_collision_initialization():
    """Test that the Collision class initializes correctly."""
    collision = Collision(20, 15)
    
    assert collision._grid_width == 20
    assert collision._grid_height == 15


def test_snake_movement():
    """Test that the Snake moves correctly."""
    snake = Snake((10, 7), 3)
    initial_head = snake.head
    
    snake.move()
    
    # Head should have moved one step in the current direction (right)
    expected_head = (initial_head[0] + 1, initial_head[1])
    assert snake.head == expected_head


def test_snake_growth():
    """Test that the Snake grows correctly."""
    snake = Snake((10, 7), 3)
    initial_length = len(snake.body)
    
    snake.grow()
    snake.move()
    
    # Length should increase by 1 after growing and moving
    assert len(snake.body) == initial_length + 1


def test_food_generation():
    """Test that food can be generated."""
    food = Food(20, 15)
    initial_position = food.position
    
    # Mock snake body to avoid actual collision checking
    snake_body = [(0, 0), (1, 0), (2, 0)]
    
    food.generate_food(snake_body)
    
    # Position should be different from initial
    assert food.position != initial_position


def test_wall_collision_detection():
    """Test wall collision detection."""
    collision = Collision(10, 10)
    
    # Test collision with left wall
    assert collision.check_wall_collision((-1, 5)) is True
    
    # Test collision with top wall
    assert collision.check_wall_collision((5, -1)) is True
    
    # Test collision with right wall
    assert collision.check_wall_collision((10, 5)) is True
    
    # Test collision with bottom wall
    assert collision.check_wall_collision((5, 10)) is True
    
    # Test no collision
    assert collision.check_wall_collision((5, 5)) is False


def test_self_collision_detection():
    """Test self collision detection."""
    collision = Collision(10, 10)
    snake_body = [(5, 5), (4, 5), (3, 5), (2, 5)]
    
    # Head collides with body
    assert collision.check_self_collision((5, 5), snake_body) is True
    
    # Head does not collide with body
    assert collision.check_self_collision((0, 0), snake_body) is False


def test_food_collision_detection():
    """Test food collision detection."""
    collision = Collision(10, 10)
    
    # Head collides with food
    assert collision.check_food_collision((5, 5), (5, 5)) is True
    
    # Head does not collide with food
    assert collision.check_food_collision((5, 5), (6, 6)) is False


@patch('pygame.init')
@patch('pygame.display.set_mode')
@patch('pygame.time.Clock')
@patch('pygame.event.get')
@patch('pygame.display.flip')
@patch('pygame.quit')
def test_game_run(mock_quit, mock_flip, mock_get_events, 
                  mock_clock, mock_set_mode, mock_pygame_init):
    """Test the basic game run functionality."""
    # Setup mocks
    mock_set_mode.return_value = MagicMock()
    mock_clock.return_value = MagicMock()
    mock_get_events.return_value = [
        MagicMock(type=pygame.QUIT)
    ]
    
    game = Game()
    
    # Mock the pygame methods to avoid actual display issues
    with patch.object(game, '_snake') as mock_snake:
        with patch.object(game, '_food') as mock_food:
            with patch.object(game, '_collision') as mock_collision:
                # Mock return values
                mock_collision.check_wall_collision.return_value = False
                mock_collision.check_self_collision.return_value = False
                mock_collision.check_food_collision.return_value = False
                mock_food.position = (5, 5)
                mock_snake.head = (10, 10)
                mock_snake.body = [(10, 10), (9, 10), (8, 10)]
                
                # Run the game
                result = game.run_game()
                
                # Verify result
                assert result == "game_over"
                
                # Verify pygame was initialized
                mock_pygame_init.assert_called_once()
                mock_quit.assert_called_once()