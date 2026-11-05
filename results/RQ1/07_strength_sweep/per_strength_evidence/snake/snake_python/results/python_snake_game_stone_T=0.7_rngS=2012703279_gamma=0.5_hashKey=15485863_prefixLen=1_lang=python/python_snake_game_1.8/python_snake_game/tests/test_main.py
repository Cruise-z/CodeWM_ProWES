"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game(screen_width=800, screen_height=600, grid_width=40, grid_height=30)
    
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.grid_width == 40
    assert game.grid_height == 30
    assert game.segment_size == 20
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert not game.running
    assert game.score == 0


def test_snake_initialization():
    """Test that the Snake class initializes correctly."""
    initial_pos = (200, 200)
    snake = Snake(initial_position=initial_pos, segment_size=20)
    
    assert snake.head == initial_pos
    assert snake.length == 1
    assert snake.direction == (1, 0)  # Start moving right


def test_food_initialization():
    """Test that the Food class initializes correctly."""
    food = Food(grid_width=40, grid_height=30, segment_size=20)
    
    assert food.segment_size == 20
    assert food.grid_width == 40
    assert food.grid_height == 30
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2


def test_collision_detection_food():
    """Test food collision detection logic."""
    # Create a snake at position (20, 20)
    snake = Snake(initial_position=(20, 20), segment_size=20)
    
    # Create food at the same position
    food = Food(grid_width=40, grid_height=30, segment_size=20)
    food.position = (20, 20)
    
    # Check collision
    assert Collision.check_food_collision(snake, food) is True
    
    # Move food to different position
    food.position = (40, 40)
    assert Collision.check_food_collision(snake, food) is False


def test_collision_detection_self():
    """Test self collision detection logic."""
    # Create a snake
    snake = Snake(initial_position=(20, 20), segment_size=20)
    
    # Grow the snake to create a body
    snake.grow()
    
    # Check no collision initially
    assert Collision.check_self_collision(snake) is False
    
    # Move snake head to overlap with body
    snake.change_direction((0, 1))  # Move down
    snake.move()
    
    # Now head should collide with body
    assert Collision.check_self_collision(snake) is True


def test_game_run_method():
    """Test that the game run method executes without errors."""
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.display.quit'), \
         patch('pygame.event.get') as mock_event_get, \
         patch('pygame.time.Clock') as mock_clock_class, \
         patch('pygame.display.flip'):
        
        # Mock the clock and events
        mock_clock = MagicMock()
        mock_clock_class.return_value = mock_clock
        mock_event_get.return_value = [
            MagicMock(type=pygame.QUIT)
        ]
        
        # Create game and run it
        game = Game(screen_width=800, screen_height=600, grid_width=40, grid_height=30)
        
        # Mock the pygame methods to avoid actual rendering
        with patch.object(game, 'handle_input'), \
             patch.object(game, 'update_game_state'), \
             patch.object(game, 'render'):
            
            result = game.run_game()
            
            # Should return "game_over" since we quit immediately
            assert result == "game_over"


def test_snake_movement():
    """Test that snake movement works correctly."""
    snake = Snake(initial_position=(20, 20), segment_size=20)
    
    # Initial state
    assert snake.head == (20, 20)
    assert snake.length == 1
    
    # Move right
    snake.change_direction((1, 0))
    snake.move()
    
    # Head should have moved right
    assert snake.head == (40, 20)
    assert snake.length == 1  # Length unchanged after move (no growth)


def test_snake_growth():
    """Test that snake growth works correctly."""
    snake = Snake(initial_position=(20, 20), segment_size=20)
    
    # Initial state
    assert snake.length == 1
    
    # Grow the snake
    snake.grow()
    
    # Length should increase
    assert snake.length == 2
    
    # Head position should remain the same, but tail should be added
    assert snake.head == (20, 20)
    assert len(snake.get_segments()) == 2


def test_food_generation():
    """Test that food generation works correctly."""
    food = Food(grid_width=40, grid_height=30, segment_size=20)
    
    # Store initial position
    initial_pos = food.position
    
    # Generate new food
    food.generate_food()
    
    # Position should be different (though unlikely to be exactly the same)
    # Just ensure it's a valid position within grid bounds
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    assert food.position[0] % 20 == 0  # Should be multiple of segment size
    assert food.position[1] % 20 == 0