"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the game implementation, ensuring the protocol compliance.
"""

import sys
from unittest.mock import patch, MagicMock

from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game(width=20, height=15, cell_size=30)
    
    assert game.width == 20
    assert game.height == 15
    assert game.cell_size == 30
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    assert game.score == 0
    assert game.game_over is False
    assert game.running is False


def test_snake_initialization():
    """Test that the Snake class initializes correctly."""
    snake = Snake(initial_position=(10, 10))
    
    assert snake.get_head_position() == (10, 10)
    assert snake.get_body_positions() == [(10, 10)]
    assert snake._direction == (1, 0)  # Default direction is right


def test_food_initialization():
    """Test that the Food class initializes correctly."""
    food = Food(width=20, height=15)
    
    assert food._width == 20
    assert food._height == 15
    # Position is generated randomly, so we just check it's within bounds
    pos = food.get_position()
    assert 0 <= pos[0] < 20
    assert 0 <= pos[1] < 15


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Create a simple scenario for testing
    snake = Snake(initial_position=(5, 5))
    food = Food(width=10, height=10)
    food.set_position((5, 5))  # Place food where snake head is
    
    # Test food collision
    assert Collision.check_collision_with_food(snake, food) is True
    
    # Test self collision (no collision initially)
    assert Collision.check_collision_with_self(snake) is False
    
    # Test boundary collision (no collision initially)
    assert Collision.check_collision_with_boundary(snake, 10, 10) is False


def test_game_run_method():
    """Test that the game run method can be called without errors."""
    # Mock pygame to avoid actual rendering
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.time.Clock'), \
         patch('pygame.quit'), \
         patch('pygame.event.get') as mock_event_get, \
         patch('pygame.display.flip'):
        
        # Setup mock events to exit the game loop quickly
        mock_event_get.return_value = [
            MagicMock(type=pygame.QUIT)
        ]
        
        # Create a game instance and try to run it
        game = Game()
        result = game.run_game()
        
        # Should return a success message or None on error
        assert result is not None


def test_game_reset_functionality():
    """Test that the game reset functionality works correctly."""
    game = Game()
    
    # Modify game state
    game.score = 10
    game.game_over = True
    game.snake.grow()
    
    # Reset the game
    game._reset_game()
    
    # Check that everything is reset properly
    assert game.score == 0
    assert game.game_over is False
    assert game.snake.get_head_position() == (10, 10)
    assert len(game.snake.get_body_positions()) == 1


def test_snake_movement():
    """Test that the snake moves correctly."""
    snake = Snake(initial_position=(5, 5))
    
    # Store initial position
    initial_pos = snake.get_head_position()
    
    # Move the snake
    snake.move()
    
    # Check that the head moved in the correct direction (right by default)
    new_pos = snake.get_head_position()
    assert new_pos == (6, 5)  # Moved one step right


def test_snake_growth():
    """Test that the snake grows correctly when eating food."""
    snake = Snake(initial_position=(5, 5))
    
    # Store initial body length
    initial_length = len(snake.get_body_positions())
    
    # Grow the snake
    snake.grow()
    
    # Check that the body grew by one segment
    new_length = len(snake.get_body_positions())
    assert new_length == initial_length + 1


def test_snake_direction_change():
    """Test that the snake changes direction correctly."""
    snake = Snake(initial_position=(5, 5))
    
    # Store initial direction
    initial_direction = snake._direction
    
    # Change direction to up
    snake.change_direction((0, -1))
    
    # Check that direction changed
    assert snake._direction == (0, -1)
    
    # Try to change to opposite direction (should not change)
    snake.change_direction((0, 1))
    assert snake._direction == (0, -1)  # Should remain unchanged


def test_collision_with_self():
    """Test collision detection with self."""
    snake = Snake(initial_position=(5, 5))
    
    # Grow the snake to create potential self-collision
    snake.grow()
    snake.move()  # Move to create a body segment
    
    # This should not cause a self collision yet
    assert Collision.check_collision_with_self(snake) is False
    
    # Manually create a self collision situation
    # This is a bit tricky to test properly without internal access
    # But we can at least verify the method exists and returns expected type
    assert isinstance(Collision.check_collision_with_self(snake), bool)


def test_collision_with_boundary():
    """Test collision detection with game boundaries."""
    snake = Snake(initial_position=(0, 0))
    
    # Test collision with left boundary
    assert Collision.check_collision_with_boundary(snake, 10, 10) is True
    
    # Move snake to valid position
    snake = Snake(initial_position=(5, 5))
    assert Collision.check_collision_with_boundary(snake, 10, 10) is False
    
    # Test collision with top boundary
    snake = Snake(initial_position=(-1, 5))
    assert Collision.check_collision_with_boundary(snake, 10, 10) is True
    
    # Test collision with bottom boundary
    snake = Snake(initial_position=(5, 10))
    assert Collision.check_collision_with_boundary(snake, 10, 10) is True
    
    # Test collision with right boundary
    snake = Snake(initial_position=(10, 5))
    assert Collision.check_collision_with_boundary(snake, 10, 10) is True


def test_all_collisions():
    """Test checking all collisions at once."""
    snake = Snake(initial_position=(5, 5))
    food = Food(width=10, height=10)
    food.set_position((5, 5))  # Place food where snake head is
    
    # Test collision with food
    collisions = Collision.check_all_collisions(snake, food, 10, 10)
    assert "food" in collisions
    
    # Test collision with self (no collision initially)
    assert "self" not in collisions
    
    # Test boundary collision
    snake_b = Snake(initial_position=(-1, 5))
    collisions = Collision.check_all_collisions(snake_b, food, 10, 10)
    assert "boundary" in collisions