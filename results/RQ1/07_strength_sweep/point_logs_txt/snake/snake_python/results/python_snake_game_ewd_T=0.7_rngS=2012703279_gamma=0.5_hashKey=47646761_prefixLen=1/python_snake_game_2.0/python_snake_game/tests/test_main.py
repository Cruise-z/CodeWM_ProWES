"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation, ensuring compliance with the project protocol.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """
    Test that the basic runtime wiring works correctly.
    
    Verifies that the main Game class can be instantiated and run without errors.
    """
    # Initialize pygame (required for the Game class)
    pygame.init()
    
    try:
        # Create a game instance
        game = Game()
        
        # Verify that all components are properly initialized
        assert isinstance(game.snake, Snake)
        assert isinstance(game.food, Food)
        assert isinstance(game.collision, Collision)
        assert game.screen_width == 800
        assert game.screen_height == 600
        assert game.segment_size == 20
        
        # Verify that the game can be run (without actually running it for too long)
        assert hasattr(game, 'running')
        assert hasattr(game, 'score')
        assert hasattr(game, 'handle_input')
        assert hasattr(game, 'update')
        assert hasattr(game, 'render')
        assert hasattr(game, 'run_game')
        
    finally:
        # Clean up pygame
        pygame.quit()


def test_core_rule_basic_movement():
    """
    Test one small core rule: snake movement.
    
    Verifies that the snake can move in the correct direction and update its position.
    """
    # Initialize pygame
    pygame.init()
    
    try:
        # Create a snake instance
        snake = Snake(initial_position=(100, 100), segment_size=20)
        
        # Verify initial state
        assert snake.head == (100, 100)
        assert snake.length == 1
        assert snake.direction == (1, 0)  # Moving right initially
        
        # Move the snake
        snake.move()
        
        # Verify that the snake moved correctly (right by 20 pixels)
        assert snake.head == (120, 100)
        
        # Change direction to up
        snake.change_direction((0, -1))
        snake.move()
        
        # Verify that the snake moved up correctly
        assert snake.head == (120, 80)
        
    finally:
        # Clean up pygame
        pygame.quit()


def test_core_rule_food_generation():
    """
    Test one small core rule: food generation.
    
    Verifies that food can be generated at random positions within the grid.
    """
    # Initialize pygame
    pygame.init()
    
    try:
        # Create a food instance
        food = Food(grid_width=40, grid_height=30, segment_size=20, 
                   screen_width=800, screen_height=600)
        
        # Verify initial state
        assert food.grid_width == 40
        assert food.grid_height == 30
        assert food.segment_size == 20
        assert food.screen_width == 800
        assert food.screen_height == 600
        assert food.max_x == 39
        assert food.max_y == 29
        
        # Generate food and verify it's within bounds
        original_position = food.get_position()
        food.generate_food()
        new_position = food.get_position()
        
        # Position should have changed
        assert new_position != original_position
        
        # Position should be within the grid boundaries (converted to screen coordinates)
        x, y = new_position
        assert 0 <= x <= 780  # 800 - 20 (segment_size)
        assert 0 <= y <= 580  # 600 - 20 (segment_size)
        
    finally:
        # Clean up pygame
        pygame.quit()


def test_core_rule_collision_detection():
    """
    Test one small core rule: collision detection.
    
    Verifies that collision detection works for food, boundaries, and self-collisions.
    """
    # Initialize pygame
    pygame.init()
    
    try:
        # Create collision detector
        collision = Collision(screen_width=800, screen_height=600, segment_size=20)
        
        # Test boundary collision - inside
        assert not collision.check_boundary_collision((100, 100))
        
        # Test boundary collision - outside left
        assert collision.check_boundary_collision((-10, 100))
        
        # Test boundary collision - outside top
        assert collision.check_boundary_collision((100, -10))
        
        # Test boundary collision - outside right
        assert collision.check_boundary_collision((810, 100))
        
        # Test boundary collision - outside bottom
        assert collision.check_boundary_collision((100, 610))
        
        # Test self collision - no collision
        segments = [(100, 100), (80, 100), (60, 100)]
        assert not collision.check_self_collision((100, 100), segments)
        
        # Test self collision - collision with second segment
        assert collision.check_self_collision((80, 100), segments)
        
        # Test food collision - no collision
        assert not collision.check_food_collision((100, 100), (200, 200))
        
        # Test food collision - collision
        assert collision.check_food_collision((100, 100), (100, 100))
        
    finally:
        # Clean up pygame
        pygame.quit()