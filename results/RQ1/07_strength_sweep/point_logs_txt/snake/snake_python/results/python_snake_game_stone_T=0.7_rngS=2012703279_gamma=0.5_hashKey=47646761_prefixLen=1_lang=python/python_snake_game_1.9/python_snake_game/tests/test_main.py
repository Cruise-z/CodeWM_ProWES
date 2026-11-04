"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation, following the protocol requirements.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    # Arrange
    board_width = 20
    board_height = 15
    
    # Act
    game = Game(board_width, board_height)
    
    # Assert
    assert game._board_width == board_width
    assert game._board_height == board_height
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    assert game._score == 0
    assert game._game_over is False


def test_snake_movement():
    """Test that the snake can move in different directions."""
    # Arrange
    initial_position = (10, 10)
    snake = Snake(initial_position, 3)
    
    # Act & Assert
    # Test initial position
    segments = snake.get_segments()
    assert segments[0] == initial_position
    
    # Move right
    snake.change_direction((1, 0))
    snake.move()
    segments = snake.get_segments()
    assert segments[0] == (11, 10)
    
    # Move down
    snake.change_direction((0, 1))
    snake.move()
    segments = snake.get_segments()
    assert segments[0] == (11, 11)
    
    # Move left
    snake.change_direction((-1, 0))
    snake.move()
    segments = snake.get_segments()
    assert segments[0] == (10, 11)
    
    # Move up
    snake.change_direction((0, -1))
    snake.move()
    segments = snake.get_segments()
    assert segments[0] == (10, 10)


def test_food_generation():
    """Test that food can be generated at random positions."""
    # Arrange
    board_width = 20
    board_height = 15
    food = Food(board_width, board_height)
    
    # Act
    position = food.get_position()
    
    # Assert
    assert isinstance(position, tuple)
    assert len(position) == 2
    assert 0 <= position[0] < board_width
    assert 0 <= position[1] < board_height


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Arrange
    board_width = 20
    board_height = 15
    collision = Collision(board_width, board_height)
    
    # Create a snake at position (5, 5)
    snake = Snake((5, 5), 3)
    
    # Create food at the same position as snake head
    food = Food(board_width, board_height)
    food._position = (5, 5)
    
    # Act & Assert
    # Test snake-food collision
    assert collision.check_snake_food_collision(snake, food) is True
    
    # Create food at different position
    food._position = (10, 10)
    
    # Test snake-food collision (should be false now)
    assert collision.check_snake_food_collision(snake, food) is False


def test_game_loop_integration():
    """Test basic integration of game components without running full game."""
    # Arrange
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.display.flip'), \
         patch('pygame.time.Clock') as mock_clock:
        
        # Mock the clock tick method to avoid delays
        mock_clock_instance = MagicMock()
        mock_clock.return_value = mock_clock_instance
        
        game = Game(10, 10)
        
        # Mock game over condition after one update
        original_update = game._update_game_state
        
        def mock_update():
            game._game_over = True
            return original_update()
        
        game._update_game_state = mock_update
        
        # Act
        result = game.run_game()
        
        # Assert
        assert result == "game_over"
        assert game._game_over is True
        mock_clock_instance.tick.assert_called_once_with(10)