"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation, ensuring the protocol compliance
and fundamental functionality works as expected.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized without errors."""
    # Initialize pygame for testing
    pygame.init()
    
    try:
        # Create a game instance with default parameters
        game = Game()
        
        # Verify that game components were created properly
        assert game is not None
        assert hasattr(game, '_snake')
        assert hasattr(game, '_food')
        assert hasattr(game, '_collision')
        assert hasattr(game, '_screen')
        assert hasattr(game, '_running')
        assert hasattr(game, '_clock')
        assert hasattr(game, '_score')
        
        # Verify the snake was initialized correctly
        assert isinstance(game._snake, Snake)
        assert hasattr(game._snake, '_segments')
        assert hasattr(game._snake, '_direction')
        
        # Verify the food was initialized correctly
        assert isinstance(game._food, Food)
        assert hasattr(game._food, '_position')
        
        # Verify the collision detector was initialized correctly
        assert isinstance(game._collision, Collision)
        
        # Verify game state
        assert game._running is True
        assert game._score == 0
        
    finally:
        pygame.quit()


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Initialize pygame for testing
    pygame.init()
    
    try:
        # Create a snake at a known position
        initial_position = (100, 100)
        snake = Snake(initial_position)
        
        # Verify initial state
        assert snake.head == initial_position
        assert len(snake.segments) == 1
        
        # Test movement
        snake.move()
        expected_position = (120, 100)  # Moving right by segment size (20)
        assert snake.head == expected_position
        
        # Test direction change
        snake.change_direction((0, -1))  # Change to up
        snake.move()
        expected_position = (120, 80)
        assert snake.head == expected_position
        
        # Test growing
        snake.grow()
        assert len(snake.segments) == 2
        
        # Test collision detection
        assert snake.check_collision(initial_position) is False
        assert snake.check_collision(expected_position) is True
        
    finally:
        pygame.quit()


def test_food_generation():
    """Test food generation and positioning."""
    # Initialize pygame for testing
    pygame.init()
    
    try:
        # Create food in a simple grid
        grid_width = 20
        grid_height = 15
        segment_size = 20
        food = Food(grid_width, grid_height, segment_size)
        
        # Verify initial food position is set
        assert hasattr(food, '_position')
        assert isinstance(food.position, tuple)
        assert len(food.position) == 2
        
        # Verify food position is within grid bounds
        x, y = food.position
        assert 0 <= x < grid_width * segment_size
        assert 0 <= y < grid_height * segment_size
        
        # Test generating food avoiding snake segments
        snake_segments = [(100, 100), (120, 100)]
        food.generate_food(snake_segments)
        
        # Verify generated food is not overlapping with snake
        assert food.position not in snake_segments
        
    finally:
        pygame.quit()


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Initialize pygame for testing
    pygame.init()
    
    try:
        # Create collision detector
        screen_width = 800
        screen_height = 600
        segment_size = 20
        collision = Collision(screen_width, screen_height, segment_size)
        
        # Test wall collision - inside bounds
        assert collision.check_wall_collision((100, 100)) is False
        
        # Test wall collision - outside bounds
        assert collision.check_wall_collision((-10, 100)) is True
        assert collision.check_wall_collision((810, 100)) is True
        assert collision.check_wall_collision((100, -10)) is True
        assert collision.check_wall_collision((100, 610)) is True
        
        # Test self collision - empty snake
        assert collision.check_self_collision([(100, 100)]) is False
        
        # Test self collision - normal case
        snake_segments = [(100, 100), (120, 100), (140, 100)]
        assert collision.check_self_collision(snake_segments) is False
        
        # Test self collision - head collides with body
        snake_segments_with_collision = [(100, 100), (120, 100), (100, 100)]
        assert collision.check_self_collision(snake_segments_with_collision) is True
        
        # Test food collision
        snake_head = (100, 100)
        food_position = (120, 100)
        assert collision.check_food_collision(snake_head, food_position) is False
        
        food_position = (100, 100)
        assert collision.check_food_collision(snake_head, food_position) is True
        
    finally:
        pygame.quit()


def test_runtime_wiring():
    """Test basic runtime wiring between game components."""
    # Initialize pygame for testing
    pygame.init()
    
    try:
        # Create game instance
        game = Game()
        
        # Verify that all required components are present and connected
        assert isinstance(game._snake, Snake)
        assert isinstance(game._food, Food)
        assert isinstance(game._collision, Collision)
        
        # Verify that the snake and food have compatible parameters
        snake_segments = game._snake.segments
        food_position = game._food.position
        
        # Verify that the snake and food don't start overlapping
        assert game._snake.head != game._food.position
        
        # Test that the collision detector has correct screen dimensions
        assert game._collision._screen_width == game._screen_width
        assert game._collision._screen_height == game._screen_height
        assert game._collision._segment_size == game._segment_size
        
        # Test that the game can be run without immediate errors
        # We just check that the run_game method exists and can be called
        assert hasattr(game, 'run_game')
        assert callable(getattr(game, 'run_game'))
        
    finally:
        pygame.quit()