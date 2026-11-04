"""
Game orchestration module for the Python Snake Game.

This module handles the main game loop, event processing, and coordination
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Tuple, Optional
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the game lifecycle.
    
    This class manages the game state, processes user input, updates game
    objects, and handles rendering.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 segment_size: int = 20) -> None:
        """
        Initialize the game with specified dimensions and settings.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            segment_size: Size of each snake segment and grid cell in pixels
        """
        # Game configuration
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        
        # Game objects
        self.snake = Snake(segment_size=segment_size)
        self.food = Food(grid_width=screen_width // segment_size,
                        grid_height=screen_height // segment_size,
                        segment_size=segment_size)
        self.collision = Collision(screen_width=screen_width,
                                  screen_height=screen_height,
                                  segment_size=segment_size)
        
        # Game state
        self.running = False
        self.score = 0
        self.clock = pygame.time.Clock()
        
        # Initialize pygame display
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
    def handle_events(self) -> None:
        """
        Handle pygame events including keyboard input for direction changes.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
            elif event.type == pygame.KEYDOWN:
                # Handle arrow key inputs to change snake direction
                if event.key == pygame.K_UP:
                    self.snake.change_direction((0, -self.segment_size))
                elif event.key == pygame.K_DOWN:
                    self.snake.change_direction((0, self.segment_size))
                elif event.key == pygame.K_LEFT:
                    self.snake.change_direction((-self.segment_size, 0))
                elif event.key == pygame.K_RIGHT:
                    self.snake.change_direction((self.segment_size, 0))
                    
    def update(self) -> None:
        """
        Update game state including snake movement and collision checking.
        """
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        head_position = self.snake.get_head_position()
        body_positions = self.snake.get_body_positions()
        food_position = self.food.get_position()
        
        # Check wall collision
        if self.collision.check_wall_collision(head_position):
            self.running = False
            return
            
        # Check self collision
        if self.collision.check_self_collision(head_position, body_positions):
            self.running = False
            return
            
        # Check food collision
        if self.collision.check_food_collision(head_position, food_position):
            # Grow the snake and generate new food
            self.snake.grow()
            self.food.generate_food()
            self.score += 1
            
    def render(self) -> None:
        """
        Render all game elements to the screen.
        """
        # Fill screen with black background
        self.screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self.snake.get_all_positions():
            pygame.draw.rect(self.screen, (0, 255, 0),
                           pygame.Rect(segment[0], segment[1],
                                     self.segment_size, self.segment_size))
        
        # Draw food
        food_pos = self.food.get_position()
        pygame.draw.rect(self.screen, (255, 0, 0),
                       pygame.Rect(food_pos[0], food_pos[1],
                                 self.segment_size, self.segment_size))
        
        # Update display
        pygame.display.flip()
        
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the game state, processes events, updates
        game objects, and renders the display until the game ends.
        """
        self.running = True
        
        while self.running:
            self.handle_events()
            self.update()
            self.render()
            self.clock.tick(10)  # Control game speed
            
        # Display final score
        print(f"Game Over! Final Score: {self.score}")