"""
Automated tests for the Python Snake Game.

This module contains tests for the core game functionality,
ensuring that the game logic works correctly without relying
on the graphical interface.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game(10, 10)
    assert game.score == 0
    assert game._width == 10
    assert game._height == 10
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)


def test_game_run_game_returns_none_on_success():
    """Test that run_game returns None when game completes successfully."""
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.time.Clock'), \
         patch('pygame.event.get') as mock_event_get, \
         patch('pygame.quit'):
        
        # Mock events to simulate normal game flow
        mock_event_get.return_value = [
            MagicMock(type=pygame.QUIT)
        ]
        
        game = Game(10, 10)
        result = game.run_game()
        assert result is None


def test_game_run_game_returns_error_message_on_failure():
    """Test that run_game returns error message when game fails."""
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.time.Clock'), \
         patch('pygame.event.get') as mock_event_get, \
         patch('pygame.quit'):
        
        # Mock events to simulate game over condition
        mock_event_get.return_value = [
            MagicMock(type=pygame.KEYDOWN, key=pygame.K_UP)
        ]
        
        game = Game(10, 10)
        # Manually set game over to trigger return path
        game._game_over = True
        result = game.run_game()
        assert result is not None
        assert "Game Over!" in result


def test_snake_movement():
    """Test that snake moves correctly in different directions."""
    snake = Snake((5, 5))
    
    # Test moving right
    snake.change_direction("RIGHT")
    snake.move()
    assert snake.head == (6, 5)
    
    # Test moving down
    snake.change_direction("DOWN")
    snake.move()
    assert snake.head == (6, 6)
    
    # Test moving left
    snake.change_direction("LEFT")
    snake.move()
    assert snake.head == (5, 6)
    
    # Test moving up
    snake.change_direction("UP")
    snake.move()
    assert snake.head == (5, 5)


def test_snake_growth():
    """Test that snake grows when instructed."""
    snake = Snake((5, 5))
    
    # Initially no growth
    assert len(snake.body) == 1
    
    # Grow the snake
    snake.grow()
    snake.move()
    
    # Should have grown by one segment
    assert len(snake.body) == 2
    
    # Grow again
    snake.grow()
    snake.move()
    
    # Should have grown by another segment
    assert len(snake.body) == 3


def test_food_generation():
    """Test that food is generated at valid positions."""
    food = Food(10, 10)
    
    # Food should be within bounds
    x, y = food.position
    assert 0 <= x < 10
    assert 0 <= y < 10
    
    # Generate new food
    old_position = food.position
    food.generate_food()
    
    # New position should be different (very unlikely to be the same)
    assert food.position != old_position


def test_food_eaten_detection():
    """Test that food eaten detection works correctly."""
    food = Food(10, 10)
    snake = Snake(food.position)  # Place snake at food position
    
    # Snake should eat the food
    assert Collision.check_food_collision(snake, food) is True
    
    # Move snake away from food
    snake.change_direction("RIGHT")
    snake.move()
    
    # Snake should not eat the food anymore
    assert Collision.check_food_collision(snake, food) is False


def test_wall_collision():
    """Test that wall collision detection works correctly."""
    snake = Snake((0, 0))  # At boundary
    snake.change_direction("LEFT")  # Try to move left off screen
    
    # Should collide with wall
    assert Collision.check_wall_collision(snake, 10, 10) is True
    
    # Move snake inside bounds
    snake = Snake((5, 5))
    snake.change_direction("UP")
    snake.move()
    
    # Should not collide with wall
    assert Collision.check_wall_collision(snake, 10, 10) is False


def test_self_collision():
    """Test that self collision detection works correctly."""
    snake = Snake((5, 5))
    
    # Move snake to create a self-collision scenario
    snake.change_direction("RIGHT")
    snake.move()
    snake.change_direction("DOWN")
    snake.move()
    snake.change_direction("LEFT")
    snake.move()
    
    # Snake should not collide with itself yet
    assert Collision.check_self_collision(snake) is False
    
    # Now make snake collide with itself
    snake.change_direction("UP")
    snake.move()
    
    # Snake should now collide with itself
    assert Collision.check_self_collision(snake) is True


def test_full_collision_check():
    """Test that full collision check works correctly."""
    # Test wall collision
    snake = Snake((0, 0))
    snake.change_direction("LEFT")
    food = Food(10, 10)
    
    assert Collision.check_collision(snake, food, 10, 10) is True
    
    # Test self collision
    snake = Snake((5, 5))
    snake.change_direction("RIGHT")
    snake.move()
    snake.change_direction("DOWN")
    snake.move()
    snake.change_direction("LEFT")
    snake.move()
    snake.change_direction("UP")
    snake.move()
    
    assert Collision.check_collision(snake, food, 10, 10) is True
    
    # Test food collision
    snake = Snake((0, 0))
    food = Food(10, 10)
    food._position = (0, 0)  # Place food at snake head
    
    assert Collision.check_collision(snake, food, 10, 10) is True


def test_game_update_state():
    """Test that game state updates correctly."""
    game = Game(10, 10)
    
    # Initially no score
    assert game.score == 0
    
    # Move snake once
    game._update_game_state()
    
    # Score should still be zero
    assert game.score == 0
    
    # Place food at snake head position to trigger eating
    game._food._position = game._snake.head
    game._update_game_state()
    
    # Score should increment
    assert game.score == 1
    
    # Snake should have grown
    assert len(game._snake.body) == 2


def test_game_draw():
    """Test that drawing doesn't raise exceptions."""
    game = Game(10, 10)
    
    # Mock pygame.Surface and pygame.Rect to avoid actual rendering
    with patch('pygame.Surface') as mock_surface, \
         patch('pygame.Rect') as mock_rect:
        
        # Setup mocks
        mock_screen = MagicMock()
        mock_surface.return_value = mock_screen
        mock_rect.return_value = MagicMock()
        
        # Call draw - this should not raise any exceptions
        game._draw(mock_screen, 20)
        
        # Verify that drawing functions were called
        assert mock_screen.fill.called
        assert mock_screen.blit.called
        assert mock_screen.flip.called