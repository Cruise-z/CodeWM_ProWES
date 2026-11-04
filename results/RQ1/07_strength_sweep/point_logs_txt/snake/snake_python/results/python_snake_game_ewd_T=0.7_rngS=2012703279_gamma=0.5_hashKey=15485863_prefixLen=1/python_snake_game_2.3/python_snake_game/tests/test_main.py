"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation, ensuring that the protocol requirements
are met and the core functionality works as expected.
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


def test_snake_movement():
    """Test that the Snake class can move correctly."""
    snake = Snake(initial_position=(20, 20), segment_size=20)
    
    # Initial state
    assert snake.head == (20, 20)
    assert snake.direction == (1, 0)  # Moving right
    
    # Move the snake
    snake.move()
    
    # After moving, head should be at (40, 20)
    assert snake.head == (40, 20)


def test_snake_growth():
    """Test that the Snake class can grow when instructed."""
    snake = Snake(initial_position=(20, 20), segment_size=20)
    
    # Initial state
    initial_segments = snake.segments
    assert len(initial_segments) == 1
    
    # Grow the snake
    snake.grow()
    
    # Should still have one segment since we're not actually moving yet
    # The grow operation just prepares for the next move
    assert len(snake.segments) == 1
    
    # Move the snake after growing
    snake.move()
    
    # Now should have two segments
    assert len(snake.segments) == 2
    assert snake.segments[0] == (40, 20)  # Head position after move
    assert snake.segments[1] == (20, 20)  # Original head position


def test_food_generation():
    """Test that the Food class can generate food at valid positions."""
    food = Food(grid_width=40, grid_height=30, segment_size=20)
    
    # Initial position should be set
    assert food.position[0] % 20 == 0  # Multiple of segment size
    assert food.position[1] % 20 == 0  # Multiple of segment size
    
    # Generate new food
    old_position = food.position
    food.generate_food()
    
    # New position should be different (though not guaranteed)
    # But it should still be a multiple of segment size
    assert food.position[0] % 20 == 0
    assert food.position[1] % 20 == 0


def test_collision_detection():
    """Test that collision detection works correctly."""
    # Create a simple scenario for testing
    snake = Snake(initial_position=(20, 20), segment_size=20)
    food = Food(grid_width=40, grid_height=30, segment_size=20)
    
    # Move snake to food position
    snake.move()
    
    # Create collision detector
    collision = Collision()
    
    # Test snake-food collision - this should be false initially
    # because the snake moved away from its original position
    assert not collision.check_snake_food_collision(snake, food)
    
    # Test boundary collision - snake is within bounds
    assert not collision.check_boundary_collision(snake, (800, 600))
    
    # Test self collision - snake is not colliding with itself
    assert not collision.check_self_collision(snake)
    
    # Test boundary collision - snake going out of bounds
    snake_borders = Snake(initial_position=(0, 0), segment_size=20)
    snake_borders.direction = (-1, 0)  # Move left
    snake_borders.move()
    
    assert collision.check_boundary_collision(snake_borders, (800, 600))


def test_game_loop_integration():
    """Integration test for basic game loop functionality."""
    # Mock pygame to avoid actual display initialization
    with patch('pygame.display.set_mode'), \
         patch('pygame.time.Clock'), \
         patch('pygame.event.get') as mock_event_get, \
         patch('pygame.display.flip'), \
         patch('pygame.font.Font'):
        
        # Mock event responses to simulate game exit
        mock_event_get.return_value = [MagicMock(type=pygame.QUIT)]
        
        # Create game and run for one frame
        game = Game(width=800, height=600, segment_size=20)
        
        # Mock the rendering methods to avoid actual drawing
        with patch.object(game, 'render'), \
             patch.object(game, 'handle_input'), \
             patch.object(game, 'update'):
            
            # Run one iteration of the game loop
            game.running = True
            game.handle_input()
            
            # Should have set running to False due to QUIT event
            assert game.running is False