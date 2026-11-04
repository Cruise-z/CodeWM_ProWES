"""
Protocol-level test for the Snake Game.

This test ensures that the basic runtime wiring works correctly
and validates one small core rule from the game logic.
"""

import pytest
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized properly."""
    game = Game()
    
    # Check that game components were created
    assert game.snake is not None
    assert game.food is not None
    assert game.screen is not None
    assert game.clock is not None
    
    # Check initial game state
    assert game.running is False
    assert game.score == 0


def test_snake_movement():
    """Test basic snake movement functionality."""
    snake = Snake(initial_position=(100, 100))
    
    # Initial state
    assert snake.get_head_position() == (100, 100)
    assert len(snake.get_all_segments()) == 1
    
    # Move right
    snake.change_direction("RIGHT")
    snake.move()
    
    # Check position after moving right
    head_pos = snake.get_head_position()
    assert head_pos == (120, 100)  # 20 pixels right
    
    # Move down
    snake.change_direction("DOWN")
    snake.move()
    
    # Check position after moving down
    head_pos = snake.get_head_position()
    assert head_pos == (120, 120)  # 20 pixels down


def test_food_positioning():
    """Test that food can be positioned randomly within bounds."""
    food = Food(grid_width=20, grid_height=15, segment_size=20, 
                screen_width=400, screen_height=300)
    
    # Get initial position
    initial_pos = food.get_position()
    
    # Randomize position
    food.randomize_position()
    new_pos = food.get_position()
    
    # Position should be within valid range (aligned to grid)
    assert 0 <= new_pos[0] <= 380  # Max x position
    assert 0 <= new_pos[1] <= 280  # Max y position
    assert new_pos[0] % 20 == 0    # Aligned to grid
    assert new_pos[1] % 20 == 0    # Aligned to grid


def test_collision_detection():
    """Test basic collision detection between snake and food."""
    # Create snake at position (0, 0)
    snake = Snake(initial_position=(0, 0))
    
    # Create food at same position
    food = Food()
    food.position = (0, 0)
    
    # Check collision - should be true
    assert Collision.check_snake_food_collision(snake, food) is True
    
    # Move snake away
    snake.move()
    
    # Check collision again - should be false
    assert Collision.check_snake_food_collision(snake, food) is False


def test_boundary_collision():
    """Test boundary collision detection."""
    # Create snake at boundary
    snake = Snake(initial_position=(0, 0))
    
    # Check collision with left boundary
    assert Collision.check_snake_boundary_collision(snake, 800, 600, 20) is True
    
    # Move snake inside bounds
    snake.segments[0] = (100, 100)
    assert Collision.check_snake_boundary_collision(snake, 800, 600, 20) is False


def test_self_collision():
    """Test self collision detection."""
    snake = Snake(initial_position=(100, 100))
    
    # No self collision initially
    assert Collision.check_snake_self_collision(snake) is False
    
    # Make snake collide with itself by moving to a position where head touches body
    # (We need to manually create a situation for this test)
    # For now we'll just test that method exists and returns boolean
    snake.segments.append((100, 100))  # Add duplicate segment
    assert Collision.check_snake_self_collision(snake) is True


def test_game_reset():
    """Test that game can be reset properly."""
    game = Game()
    
    # Modify game state
    game.score = 10
    game.snake.grow()
    
    # Reset game
    game.reset_game()
    
    # Check that game was reset
    assert game.score == 0
    assert len(game.snake.get_all_segments()) == 1
    assert game.snake.direction == "RIGHT"


def test_imports_work():
    """Test that all modules can be imported correctly."""
    # These imports should not raise ImportError
    from python_snake_game.game import Game
    from python_snake_game.snake import Snake
    from python_snake_game.food import Food
    from python_snake_game.collision import Collision
    
    # Verify they are the correct classes
    assert Game.__name__ == "Game"
    assert Snake.__name__ == "Snake"
    assert Food.__name__ == "Food"
    assert Collision.__name__ == "Collision"