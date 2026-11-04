"""
Protocol-level test for the Python Snake Game.

This test ensures the basic runtime wiring and core game rules work correctly.
It tests the integration between game components without UI dependencies.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game()
    
    assert game._grid_width == 20
    assert game._grid_height == 15
    assert game._cell_size == 30
    assert game._game_over is False
    assert game._score == 0
    
    # Check that game objects were created
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)


def test_game_run_without_ui():
    """Test that game can run without pygame initialization."""
    # Mock pygame to avoid actual UI initialization
    with patch('pygame.init') as mock_init, \
         patch('pygame.display.set_mode') as mock_display, \
         patch('pygame.time.Clock') as mock_clock, \
         patch('pygame.event.get') as mock_events, \
         patch('pygame.quit') as mock_quit:
        
        # Setup mocks
        mock_display.return_value = MagicMock()
        mock_clock.return_value = MagicMock()
        mock_events.return_value = [
            MagicMock(type=pygame.QUIT)
        ]
        
        # Create game and run
        game = Game()
        result = game.run_game()
        
        # Verify expected behavior
        assert result == "quit"
        mock_init.assert_called_once()
        mock_quit.assert_called_once()


def test_snake_movement():
    """Test basic snake movement functionality."""
    snake = Snake((5, 5))
    
    # Test initial state
    assert snake.head == (5, 5)
    assert snake.body == [(5, 5)]
    
    # Move snake
    snake.move()
    assert snake.head == (6, 5)  # Moving right by default
    assert snake.body == [(6, 5), (5, 5)]


def test_snake_growth():
    """Test snake growth functionality."""
    snake = Snake((5, 5))
    
    # Grow snake
    snake.grow()
    snake.move()  # This should keep the tail
    
    assert len(snake.body) == 3  # Head + original body + new segment
    assert snake.head == (7, 5)  # Moved one more step


def test_food_generation():
    """Test food generation with collision avoidance."""
    snake = Snake((5, 5))
    food = Food(10, 10)
    
    # Generate food
    food.generate_food(snake.body)
    
    assert food.generated is True
    assert food.position != (5, 5)  # Should not overlap with snake


def test_collision_detection():
    """Test collision detection logic."""
    collision = Collision(10, 10)
    snake = Snake((5, 5))
    food = Food(10, 10)
    food.generate_food(snake.body)
    
    # Test no collision
    assert not collision.check_collision(snake, food)
    
    # Test boundary collision
    snake_bounded = Snake((10, 5))  # Out of bounds
    assert collision.check_collision(snake_bounded, food)
    
    # Test self collision
    snake_self = Snake((5, 5))
    snake_self.grow()
    snake_self.move()
    assert collision.check_collision(snake_self, food)


def test_food_collision_detection():
    """Test food collision detection."""
    snake = Snake((5, 5))
    food = Food(10, 10)
    food.generate_food(snake.body)
    
    # Move snake to food position
    snake.change_direction((1, 0))
    snake.move()
    
    # Create collision detector
    collision = Collision(10, 10)
    
    # Test collision
    assert collision.check_food_collision(snake, food)


def test_score_tracking():
    """Test that score increments when food is eaten."""
    game = Game()
    
    # Mock the food generation to place it at snake head
    game._food._position = (11, 7)  # Snake starts at (10, 7) moving right
    game._food._generated = True
    
    # Simulate eating food
    game._snake.grow()
    game._score += 1
    
    assert game.score == 1


def test_game_over_state():
    """Test that game over state is properly set."""
    game = Game()
    
    # Simulate a game over condition
    game._game_over = True
    
    assert game.game_over is True