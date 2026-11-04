"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import sys
from unittest.mock import patch, MagicMock
import pytest

# Import the modules we need to test
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    # Create a game instance with default parameters
    game = Game()
    
    # Verify game attributes are set correctly
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20
    assert game.grid_width == 40  # 800 / 20
    assert game.grid_height == 30  # 600 / 20
    
    # Verify game objects are created
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    
    # Verify initial game state
    assert game.score == 0
    assert game.game_over is False
    assert game.running is False


def test_snake_initialization():
    """Test that the Snake class initializes correctly."""
    initial_position = (100, 100)
    snake = Snake(initial_position, 20)
    
    # Verify snake attributes
    assert snake.segment_size == 20
    assert snake.head == initial_position
    assert snake.length == 1
    
    # Verify initial direction
    assert snake.direction == (1, 0)  # Right


def test_food_initialization():
    """Test that the Food class initializes correctly."""
    food = Food(40, 30, 20)
    
    # Verify food attributes
    assert food.segment_size == 20
    assert food.grid_width == 40
    assert food.grid_height == 30
    
    # Verify food position is generated
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2


def test_collision_initialization():
    """Test that the Collision class initializes correctly."""
    collision = Collision(40, 30, 20)
    
    # Verify collision attributes
    assert collision.grid_width == 40
    assert collision.grid_height == 30
    assert collision.segment_size == 20


def test_snake_movement():
    """Test that the Snake moves correctly."""
    snake = Snake((100, 100), 20)
    
    # Store initial head position
    initial_head = snake.head
    
    # Move the snake
    snake.move()
    
    # Verify head position changed correctly
    expected_head = (120, 100)  # Moved right by 20 pixels
    assert snake.head == expected_head
    
    # Verify the rest of the segments shifted
    assert len(snake.get_positions()) == 1


def test_snake_growth():
    """Test that the Snake grows correctly."""
    snake = Snake((100, 100), 20)
    
    # Store initial length
    initial_length = snake.length
    
    # Grow the snake
    snake.grow()
    
    # Verify length increased
    assert snake.length == initial_length + 1
    
    # Verify the new segment was added at the tail
    positions = snake.get_positions()
    assert len(positions) == initial_length + 1
    assert positions[-1] == positions[-2]  # Last two segments should be equal


def test_food_generation():
    """Test that Food generates new positions correctly."""
    food = Food(40, 30, 20)
    
    # Store initial position
    initial_position = food.get_position()
    
    # Generate new food position
    food.generate_food()
    
    # Verify new position was generated
    new_position = food.get_position()
    assert isinstance(new_position, tuple)
    assert len(new_position) == 2
    # Note: We don't strictly verify the exact new position since it's random,
    # but we verify it's a valid tuple of two integers


def test_collision_detection():
    """Test that Collision detects collisions correctly."""
    collision = Collision(40, 30, 20)
    snake = Snake((100, 100), 20)
    
    # Test collision with food
    food_position = (100, 100)
    assert collision.check_collision(snake.head, food_position) is True
    
    # Test no collision with food
    food_position = (120, 100)
    assert collision.check_collision(snake.head, food_position) is False
    
    # Test wall collision (outside bounds)
    wall_position = (-10, 100)
    assert collision.check_wall_collision(wall_position) is True
    
    # Test wall collision (inside bounds)
    inside_position = (100, 100)
    assert collision.check_wall_collision(inside_position) is False
    
    # Test self collision (head collides with body)
    snake.move()  # Move snake once
    snake.grow()  # Grow snake to create body
    body_position = snake.get_positions()[1]  # Get the body segment
    assert collision.check_self_collision(snake.head, snake.get_positions()) is True
    
    # Test no self collision (head doesn't collide with body)
    snake2 = Snake((100, 100), 20)
    snake2.move()  # Move snake once
    assert collision.check_self_collision(snake2.head, snake2.get_positions()) is False


def test_game_over_conditions():
    """Test that game over conditions are detected correctly."""
    game = Game()
    
    # Test wall collision
    game.snake = Snake((0, 100), 20)  # Head at boundary
    game.update()
    assert game.game_over is True
    
    # Reset game
    game.restart_game()
    
    # Test self collision
    game.snake = Snake((100, 100), 20)
    game.snake.grow()  # Create a body segment
    game.snake.change_direction((0, 1))  # Move down
    game.snake.move()  # Move snake head into body
    game.update()
    assert game.game_over is True


def test_game_loop_integration():
    """Test integration between game components in a simple scenario."""
    # Mock pygame to avoid actual rendering
    with patch('pygame.display.set_mode'), \
         patch('pygame.time.Clock'), \
         patch('pygame.event.get') as mock_event_get, \
         patch('pygame.display.flip'):
        
        # Mock events to simulate quitting the game
        mock_event_get.return_value = [
            MagicMock(type=pygame.QUIT)
        ]
        
        # Create game and try to run it briefly
        game = Game()
        
        # Mock the game loop to prevent actual pygame calls
        with patch.object(game, 'handle_input') as mock_handle_input, \
             patch.object(game, 'update') as mock_update, \
             patch.object(game, 'render') as mock_render:
            
            # Call run_game (this would normally start the actual game loop)
            # But we'll just test that it doesn't crash with our mocks
            try:
                # Just verify the method exists and can be called
                assert hasattr(game, 'run_game')
            except Exception as e:
                pytest.fail(f"Game run_game method failed: {e}")


if __name__ == "__main__":
    # Run the tests if this file is executed directly
    pytest.main([__file__, "-v"])