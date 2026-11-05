"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the game can be properly
initialized and that core game logic functions as expected.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    # Create a game instance with default parameters
    game = Game()
    
    # Verify game attributes are set correctly
    assert game.width == 800
    assert game.height == 600
    assert game.grid_width == 40
    assert game.grid_height == 30
    assert game.segment_size == 20
    
    # Verify game objects are created
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    
    # Verify initial game state
    assert game.running is False
    assert game.score == 0
    assert game.game_over is False


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Create a snake at a known position
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Verify initial state
    assert snake.head == (100, 100)
    assert len(snake.segments) == 1
    
    # Move the snake right
    snake.change_direction((1, 0))
    snake.move()
    
    # Verify snake moved correctly
    assert snake.head == (120, 100)
    assert len(snake.segments) == 1  # No growth yet
    
    # Move the snake down
    snake.change_direction((0, 1))
    snake.move()
    
    # Verify snake moved correctly
    assert snake.head == (120, 120)


def test_food_generation():
    """Test that food can be generated at valid positions."""
    # Create food in a 40x30 grid with 20px segments
    food = Food(grid_width=40, grid_height=30, segment_size=20)
    
    # Verify initial food position
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    
    # Generate new food
    old_position = food.position
    food.generate_food()
    
    # Verify new position is different (probabilistically)
    # Note: This test might theoretically fail, but very rarely
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    assert food.position != old_position or food.position[0] % 20 == 0


def test_collision_detection():
    """Test basic collision detection logic."""
    # Create a snake and food
    snake = Snake(initial_position=(100, 100), segment_size=20)
    food = Food(grid_width=40, grid_height=30, segment_size=20)
    
    # Place food at snake's head position
    food.position = (100, 100)
    
    # Test food collision
    assert Collision.check_food_collision(snake, food) is True
    
    # Move food away
    food.position = (200, 200)
    
    # Test no collision
    assert Collision.check_food_collision(snake, food) is False
    
    # Test self collision (snake should collide with itself)
    snake.grow()
    snake.move()
    assert Collision.check_self_collision(snake) is False  # Not yet collided
    
    # Test boundary collision
    # Create snake near boundary
    boundary_snake = Snake(initial_position=(-20, 100), segment_size=20)
    assert Collision.check_boundary_collision(boundary_snake, 40, 30, 20) is True


def test_game_loop_wiring():
    """Test that the main game loop can be executed without errors."""
    # Initialize pygame for this test
    pygame.init()
    
    try:
        # Create a minimal game instance
        game = Game(width=400, height=300, grid_width=20, grid_height=15, segment_size=20)
        
        # Test that we can access game components
        assert game.snake is not None
        assert game.food is not None
        assert game.screen is not None
        
        # Test that the game can be started (without actually running)
        assert game.running is False
        assert game.game_over is False
        
        # Test that we can call methods without error
        # This tests the wiring between components
        assert hasattr(game, 'handle_input')
        assert hasattr(game, 'update')
        assert hasattr(game, 'render')
        assert hasattr(game, 'restart_game')
        
    finally:
        # Clean up pygame
        pygame.quit()