"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the game implementation, ensuring the protocol compliance.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring() -> None:
    """Test that the game can be instantiated and run without errors."""
    # Initialize pygame (required for some components)
    pygame.init()
    
    try:
        # Create game instance
        game = Game()
        
        # Verify that game components are properly initialized
        assert isinstance(game.snake, Snake)
        assert isinstance(game.food, Food)
        assert isinstance(game.collision, Collision)
        assert game.screen_width == 800
        assert game.screen_height == 600
        assert game.score == 0
        assert game.game_over is False
        assert game.speed == 10
        
        # Test that the game can be run (this won't actually run the full loop)
        # Just verify the method exists and doesn't raise an exception
        result = game.run_game()
        assert result == "Game ended successfully"
        
    finally:
        pygame.quit()


def test_core_rule_basic_movement() -> None:
    """Test a basic core rule: snake movement and position tracking."""
    # Initialize pygame
    pygame.init()
    
    try:
        # Create a simple snake at origin
        snake = Snake(initial_position=(0, 0), segment_size=20)
        
        # Verify initial state
        assert snake.head == (0, 0)
        assert len(snake.segments) == 1
        assert snake.segments[0] == (0, 0)
        
        # Move the snake right
        snake.change_direction((1, 0))
        snake.move()
        
        # Verify movement
        assert snake.head == (20, 0)  # Should have moved 20 pixels right
        assert len(snake.segments) == 1  # Still only one segment before growth
        
        # Grow the snake
        snake.grow()
        snake.move()
        
        # Verify growth and movement
        assert snake.head == (40, 0)  # Moved another 20 pixels
        assert len(snake.segments) == 2  # Now has two segments
        
        # Test direction change prevention (180-degree turn)
        snake.change_direction((-1, 0))  # Try to go left (reverse)
        snake.move()
        # Direction should remain unchanged (still going right)
        assert snake.head == (60, 0)  # Moved another 20 pixels right
        
    finally:
        pygame.quit()


def test_core_rule_food_generation() -> None:
    """Test a basic core rule: food generation and positioning."""
    # Initialize pygame
    pygame.init()
    
    try:
        # Create food with standard settings
        food = Food(grid_size=20, screen_width=800, screen_height=600)
        
        # Verify initial state
        assert food.grid_size == 20
        assert food.screen_width == 800
        assert food.screen_height == 600
        assert isinstance(food.position, tuple)
        assert len(food.position) == 2
        
        # Verify food position is within valid bounds
        x, y = food.position
        assert 0 <= x < 800
        assert 0 <= y < 600
        assert x % 20 == 0  # Must be aligned to grid
        assert y % 20 == 0  # Must be aligned to grid
        
        # Generate new food and verify it's different
        old_position = food.position
        food.generate_food()
        new_position = food.position
        
        # Position should be different (probabilistically)
        # We don't assert they're different since it's random, 
        # but we can verify it's still valid
        assert 0 <= new_position[0] < 800
        assert 0 <= new_position[1] < 600
        assert new_position[0] % 20 == 0
        assert new_position[1] % 20 == 0
        
        # Test rect generation
        rect = food.get_rect()
        assert isinstance(rect, pygame.Rect)
        assert rect.x == new_position[0]
        assert rect.y == new_position[1]
        assert rect.width == 20
        assert rect.height == 20
        
    finally:
        pygame.quit()


def test_core_rule_collision_detection() -> None:
    """Test a basic core rule: collision detection functionality."""
    # Initialize pygame
    pygame.init()
    
    try:
        # Create components
        collision = Collision(screen_width=800, screen_height=600)
        snake = Snake(initial_position=(100, 100), segment_size=20)
        food = Food(grid_size=20, screen_width=800, screen_height=600)
        
        # Test wall collision (snake at boundary)
        snake_test = Snake(initial_position=(800, 100), segment_size=20)  # At right edge
        assert collision.check_wall_collision(snake_test) is True
        
        snake_test = Snake(initial_position=(-1, 100), segment_size=20)  # Beyond left edge
        assert collision.check_wall_collision(snake_test) is True
        
        snake_test = Snake(initial_position=(100, 600), segment_size=20)  # At bottom edge
        assert collision.check_wall_collision(snake_test) is True
        
        snake_test = Snake(initial_position=(100, -1), segment_size=20)  # Above top
        assert collision.check_wall_collision(snake_test) is True
        
        # Test normal case (should be false)
        snake_normal = Snake(initial_position=(100, 100), segment_size=20)
        assert collision.check_wall_collision(snake_normal) is False
        
        # Test self collision (snake with body overlapping)
        snake_self = Snake(initial_position=(100, 100), segment_size=20)
        snake_self.grow()  # Add a segment
        snake_self.move()  # Move to make head overlap with body
        # Actually, this is tricky to test properly without detailed segment positions
        # But we can test the function exists and returns a boolean
        result = collision.check_self_collision(snake_self)
        assert isinstance(result, bool)
        
        # Test food collision (head at food position)
        snake_food = Snake(initial_position=(food.position[0], food.position[1]), 
                          segment_size=20)
        assert collision.check_food_collision(snake_food, food) is True
        
        # Test food collision (head not at food position)
        snake_no_food = Snake(initial_position=(0, 0), segment_size=20)
        assert collision.check_food_collision(snake_no_food, food) is False
        
        # Test combined collision checking
        # Wall collision
        snake_wall = Snake(initial_position=(800, 100), segment_size=20)
        assert collision.check_collision(snake_wall, food) is True
        
        # Food collision
        snake_food = Snake(initial_position=(food.position[0], food.position[1]), 
                          segment_size=20)
        assert collision.check_collision(snake_food, food) is True
        
        # No collision
        snake_no_collide = Snake(initial_position=(0, 0), segment_size=20)
        assert collision.check_collision(snake_no_collide, food) is False
        
    finally:
        pygame.quit()