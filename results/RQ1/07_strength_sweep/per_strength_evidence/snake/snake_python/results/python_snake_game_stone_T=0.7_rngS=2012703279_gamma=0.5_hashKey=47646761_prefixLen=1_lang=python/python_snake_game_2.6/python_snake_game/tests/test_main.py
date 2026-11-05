"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
as specified in the task requirements.
"""

import pygame
from unittest.mock import patch

from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    # Arrange
    board_width = 20
    board_height = 15
    initial_snake_length = 3
    cell_size = 30
    
    # Act
    game = Game(
        board_width=board_width,
        board_height=board_height,
        initial_snake_length=initial_snake_length,
        cell_size=cell_size
    )
    
    # Assert
    assert game._board_width == board_width
    assert game._board_height == board_height
    assert game._cell_size == cell_size
    assert game._score == 0
    assert game._game_over is False
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)


def test_snake_movement():
    """Test that the Snake class can move correctly."""
    # Arrange
    initial_position = (5, 5)
    initial_length = 3
    snake = Snake(initial_position=initial_position, initial_length=initial_length)
    
    # Act
    initial_segments = snake.get_segments()
    snake.move()
    moved_segments = snake.get_segments()
    
    # Assert
    assert len(initial_segments) == initial_length
    assert len(moved_segments) == initial_length
    # Head should have moved one step to the right (default direction)
    expected_head = (initial_position[0] + 1, initial_position[1])
    assert moved_segments[0] == expected_head
    # Tail should have been removed
    assert moved_segments[-1] == initial_segments[-1]


def test_food_generation():
    """Test that the Food class can generate food at valid positions."""
    # Arrange
    board_width = 10
    board_height = 10
    food = Food(board_width=board_width, board_height=board_height)
    
    # Act
    initial_position = food.get_position()
    food.generate_food()
    new_position = food.get_position()
    
    # Assert
    assert 0 <= initial_position[0] < board_width
    assert 0 <= initial_position[1] < board_height
    assert 0 <= new_position[0] < board_width
    assert 0 <= new_position[1] < board_height
    assert food.is_eaten() is False


def test_collision_detection():
    """Test that the Collision class can detect basic collisions."""
    # Arrange
    board_width = 10
    board_height = 10
    collision = Collision(board_width=board_width, board_height=board_height)
    
    # Create a snake that will hit the boundary
    snake = Snake(initial_position=(0, 5), initial_length=1)
    # Move snake left to hit boundary
    snake.change_direction((-1, 0))
    snake.move()
    
    # Create food at the same position as snake head
    food = Food(board_width=board_width, board_height=board_height)
    food._position = snake.get_head()
    food._is_eaten = False
    
    # Act & Assert
    # Check boundary collision
    assert collision.check_collision_with_boundaries(snake) is True
    
    # Check food collision
    assert collision.check_food_collision(snake, food) is True
    
    # Create snake that doesn't collide
    safe_snake = Snake(initial_position=(5, 5), initial_length=1)
    safe_food = Food(board_width=board_width, board_height=board_height)
    safe_food._position = (100, 100)  # Position far away
    safe_food._is_eaten = False
    
    assert collision.check_food_collision(safe_snake, safe_food) is False


def test_runtime_wiring():
    """Test basic runtime wiring - ensure all components can work together."""
    # Arrange
    with patch('pygame.init'), patch('pygame.display.set_mode'), \
         patch('pygame.display.flip'), patch('pygame.time.Clock'):
        
        # Act
        game = Game()
        
        # Assert
        assert isinstance(game, Game)
        assert isinstance(game._snake, Snake)
        assert isinstance(game._food, Food)
        assert isinstance(game._collision, Collision)
        assert game._score == 0
        assert game._game_over is False