"""
Protocol-level test for the Snake game.

This test ensures that the basic runtime wiring works correctly
and validates one small core rule of the game.
"""

import pygame
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """Test that the basic runtime wiring works correctly."""
    # Test that we can create a Game instance without errors
    game = Game()
    
    # Verify that all components are properly initialized
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    assert game._screen_width == 800
    assert game._screen_height == 600
    assert game._segment_size == 20
    assert not game._game_over
    assert game._score == 0


def test_core_rule_food_generation():
    """Test one small core rule: food generation avoids snake positions."""
    # Create a simple game scenario
    game = Game(screen_width=400, screen_height=400, segment_size=20)
    
    # Mock the pygame display to avoid initialization issues
    with patch('pygame.display.set_mode') as mock_set_mode, \
         patch('pygame.display.quit'), \
         patch('pygame.quit'):
        
        # Set up a snake at a known position
        snake_start_pos = (100, 100)
        game._snake = Snake(snake_start_pos, 20)
        
        # Place snake segments
        game._snake._segments = [(100, 100), (80, 100), (60, 100)]
        
        # Generate food and check it doesn't overlap with snake
        game._food.generate_food(game._snake.get_segments())
        food_pos = game._food.get_position()
        
        # Ensure food position is not overlapping with any snake segment
        snake_positions = game._snake.get_segments()
        assert food_pos not in snake_positions
        
        # Also verify food was marked as not eaten
        assert not game._food.is_eaten()


def test_core_rule_collision_detection():
    """Test one small core rule: collision detection works correctly."""
    # Create a simple game scenario
    game = Game(screen_width=400, screen_height=400, segment_size=20)
    
    # Mock the pygame display to avoid initialization issues
    with patch('pygame.display.set_mode') as mock_set_mode, \
         patch('pygame.display.quit'), \
         patch('pygame.quit'):
        
        # Set up a snake at a known position
        snake_start_pos = (100, 100)
        game._snake = Snake(snake_start_pos, 20)
        
        # Set up collision system
        game._collision = Collision(400, 400, 20)
        
        # Test boundary collision
        boundary_collision = game._collision.check_boundary_collision((-10, 100))
        assert boundary_collision is True
        
        boundary_collision = game._collision.check_boundary_collision((410, 100))
        assert boundary_collision is True
        
        boundary_collision = game._collision.check_boundary_collision((100, -10))
        assert boundary_collision is True
        
        boundary_collision = game._collision.check_boundary_collision((100, 410))
        assert boundary_collision is True
        
        # Test no boundary collision
        boundary_collision = game._collision.check_boundary_collision((100, 100))
        assert boundary_collision is False
        
        # Test self collision
        game._snake._segments = [(100, 100), (80, 100), (100, 100)]  # Head collides with body
        self_collision = game._collision.check_self_collision(game._snake.get_segments())
        assert self_collision is True
        
        # Test no self collision
        game._snake._segments = [(100, 100), (80, 100), (60, 100)]
        self_collision = game._collision.check_self_collision(game._snake.get_segments())
        assert self_collision is False


def test_core_rule_snake_movement():
    """Test one small core rule: snake movement changes position correctly."""
    # Create a simple snake
    snake = Snake((100, 100), 20)
    
    # Test initial state
    assert snake.get_head_position() == (100, 100)
    assert len(snake.get_segments()) == 1
    
    # Move snake right
    snake.change_direction((1, 0))
    snake.move()
    
    # Check that head moved correctly
    head_pos = snake.get_head_position()
    assert head_pos == (120, 100)
    
    # Check that segment list now has two elements
    segments = snake.get_segments()
    assert len(segments) == 2
    assert segments[0] == (120, 100)  # Head
    assert segments[1] == (100, 100)  # Tail (was head before move)


def test_core_rule_food_consumption():
    """Test one small core rule: snake grows when eating food."""
    # Create a simple game
    game = Game(screen_width=400, screen_height=400, segment_size=20)
    
    # Mock the pygame display to avoid initialization issues
    with patch('pygame.display.set_mode') as mock_set_mode, \
         patch('pygame.display.quit'), \
         patch('pygame.quit'):
        
        # Set up a snake at a known position
        snake_start_pos = (100, 100)
        game._snake = Snake(snake_start_pos, 20)
        
        # Set up food at a known position
        game._food._position = (120, 100)
        game._food._is_eaten = False
        
        # Set up collision system
        game._collision = Collision(400, 400, 20)
        
        # Simulate snake eating food
        snake_head = game._snake.get_head_position()
        food_pos = game._food.get_position()
        
        # Check that food collision occurs
        collision = game._collision.check_food_collision(snake_head, food_pos)
        assert collision is True
        
        # Grow the snake (as would happen in game loop)
        original_length = len(game._snake.get_segments())
        game._snake.grow()
        new_length = len(game._snake.get_segments())
        
        # Check that snake grew by one segment
        assert new_length == original_length + 1