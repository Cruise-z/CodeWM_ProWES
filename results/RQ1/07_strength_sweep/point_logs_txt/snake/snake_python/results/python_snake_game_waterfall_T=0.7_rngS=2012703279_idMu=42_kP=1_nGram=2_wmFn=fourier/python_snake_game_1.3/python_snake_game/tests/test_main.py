"""
Protocol-level test for the Python Snake Game.

This test ensures the basic runtime wiring and one small core rule work correctly.
It tests the integration between the main components without requiring GUI rendering.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game(width=800, height=600, grid_width=20, grid_height=15, segment_size=20)
    
    # Check that game components are properly initialized
    assert game.width == 800
    assert game.height == 600
    assert game.grid_width == 20
    assert game.grid_height == 15
    assert game.segment_size == 20
    
    # Check that game components are instances of correct classes
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)


def test_snake_movement():
    """Test basic snake movement functionality."""
    snake = Snake(initial_position=(100, 100), initial_direction=(1, 0), segment_size=20)
    
    # Check initial state
    assert snake.get_head_position() == (100, 100)
    assert len(snake.get_segments()) == 1
    
    # Move the snake
    snake.move()
    
    # Check that head moved correctly
    assert snake.get_head_position() == (120, 100)
    assert len(snake.get_segments()) == 1


def test_snake_growth():
    """Test snake growth functionality."""
    snake = Snake(initial_position=(100, 100), initial_direction=(1, 0), segment_size=20)
    
    # Check initial state
    assert len(snake.get_segments()) == 1
    
    # Grow the snake
    snake.grow()
    
    # Check that snake grew
    assert len(snake.get_segments()) == 2
    assert snake.get_segments()[-1] == (100, 100)  # Tail should be at original head position


def test_food_generation():
    """Test food generation functionality."""
    food = Food(grid_width=20, grid_height=15, segment_size=20)
    
    # Check that food has a position
    pos = food.get_position()
    assert isinstance(pos, tuple)
    assert len(pos) == 2
    assert pos[0] % 20 == 0  # Position should be multiple of segment size
    assert pos[1] % 20 == 0


def test_collision_detection():
    """Test basic collision detection."""
    # Create a simple collision handler
    collision = Collision(grid_width=20, grid_height=15, segment_size=20)
    
    # Create a snake at the origin
    snake = Snake(initial_position=(0, 0), initial_direction=(1, 0), segment_size=20)
    
    # Create food at the same position as snake head
    food = Food(grid_width=20, grid_height=15, segment_size=20)
    food.position = (0, 0)
    
    # Check collision with food
    result = collision.check_collision(snake, food)
    assert result == "food"


def test_boundary_collision():
    """Test boundary collision detection."""
    collision = Collision(grid_width=20, grid_height=15, segment_size=20)
    snake = Snake(initial_position=(0, 0), initial_direction=(-1, 0), segment_size=20)
    
    # Food positioned away from snake
    food = Food(grid_width=20, grid_height=15, segment_size=20)
    food.position = (100, 100)
    
    # Check collision with boundary (snake moving left from origin)
    result = collision.check_collision(snake, food)
    assert result == "boundary"


def test_self_collision():
    """Test self collision detection."""
    collision = Collision(grid_width=20, grid_height=15, segment_size=20)
    
    # Create a snake that will collide with itself
    snake = Snake(initial_position=(100, 100), initial_direction=(1, 0), segment_size=20)
    snake.move()  # Move to (120, 100)
    snake.change_direction((0, 1))  # Turn up
    snake.move()  # Move to (120, 80)
    snake.change_direction((-1, 0))  # Turn left
    snake.move()  # Move to (100, 80)
    snake.change_direction((0, -1))  # Turn down
    snake.move()  # Move to (100, 100) - this should cause self collision
    
    # Food positioned away
    food = Food(grid_width=20, grid_height=15, segment_size=20)
    food.position = (200, 200)
    
    # Check self collision
    result = collision.check_collision(snake, food)
    assert result == "self"


def test_game_over_condition():
    """Test that game over condition is detected correctly."""
    game = Game(width=800, height=600, grid_width=20, grid_height=15, segment_size=20)
    
    # Create a snake that will hit boundary
    game.snake = Snake(initial_position=(0, 0), initial_direction=(-1, 0), segment_size=20)
    
    # Set food away from snake
    game.food.position = (100, 100)
    
    # Check if game is over due to boundary collision
    assert game._is_game_over() == True


def test_reset_game():
    """Test that game can be reset properly."""
    game = Game(width=800, height=600, grid_width=20, grid_height=15, segment_size=20)
    
    # Store initial state
    initial_snake_segments = game.snake.get_segments()[:]
    initial_food_pos = game.food.get_position()
    
    # Modify game state
    game.snake.grow()
    game.food.generate_food()
    
    # Reset game
    game._reset_game()
    
    # Check that game was reset
    assert game.snake.get_segments() == initial_snake_segments
    assert game.food.get_position() != initial_food_pos


def test_game_run_returns_quit():
    """Test that game run returns 'quit' when closed."""
    with patch('pygame.event.get') as mock_event_get:
        # Mock pygame events to immediately quit
        mock_event_get.return_value = [MagicMock(type=pygame.QUIT)]
        
        with patch('pygame.display.set_mode'):
            with patch('pygame.time.Clock'):
                game = Game()
                result = game.run_game()
                assert result == "quit"