"""
Game orchestration module for the Python Snake Game.

This module handles the main game loop, event processing, and coordination
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Tuple, Optional
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the game lifecycle.
    
    This class manages the game state, processes user input,
    updates game objects, and handles rendering.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 grid_size: int = 20) -> None:
        """
        Initialize the game with specified screen dimensions and grid size.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            grid_size: Size of each grid cell in pixels
        """
        # Game configuration
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.grid_size = grid_size
        
        # Game objects
        self.snake = Snake(segment_size=grid_size)
        self.food = Food(grid_size=grid_size, screen_width=screen_width,
                         screen_height=screen_height)
        
        # Game state
        self.running = False
        self.score = 0
        
        # Pygame setup
        pygame.display.set_caption("Python Snake Game")
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        self.clock = pygame.time.Clock()
        
    def handle_events(self) -> None:
        """
        Handle pygame events including keyboard input and window closing.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
            elif event.type == pygame.KEYDOWN:
                # Handle arrow key inputs for direction changes
                if event.key == pygame.K_UP:
                    self.snake.change_direction((0, -self.grid_size))
                elif event.key == pygame.K_DOWN:
                    self.snake.change_direction((0, self.grid_size))
                elif event.key == pygame.K_LEFT:
                    self.snake.change_direction((-self.grid_size, 0))
                elif event.key == pygame.K_RIGHT:
                    self.snake.change_direction((self.grid_size, 0))
                    
    def update(self) -> None:
        """
        Update game state including snake movement and collision checking.
        """
        # Move the snake
        self.snake.move()
        
        # Check for food collision
        if Collision.check_snake_food_collision(self.snake, self.food):
            # Grow the snake and generate new food
            self.snake.grow()
            self.food.generate_food()
            self.score += 10
            
        # Check for boundary collision
        if Collision.check_snake_boundary_collision(
                self.snake, self.screen_width, self.screen_height, self.grid_size):
            self.running = False
            
        # Check for self collision
        if Collision.check_snake_self_collision(self.snake):
            self.running = False
            
    def render(self) -> None:
        """
        Render all game elements to the screen.
        """
        # Fill the screen with black background
        self.screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self.snake.get_all_segments():
            pygame.draw.rect(
                self.screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self.grid_size, self.grid_size)
            )
            
        # Draw food
        food_pos = self.food.get_position()
        pygame.draw.rect(
            self.screen,
            (255, 0, 0),  # Red color
            pygame.Rect(food_pos[0], food_pos[1], self.grid_size, self.grid_size)
        )
        
        # Update the display
        pygame.display.flip()
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the game result ("quit" or "game_over")
        """
        self.running = True
        
        # Main game loop
        while self.running:
            self.handle_events()
            self.update()
            self.render()
            self.clock.tick(10)  # Control game speed
            
        return "game_over"