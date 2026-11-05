"""
Game orchestration module for the Python Snake Game.

This module handles the main game loop, manages game state,
and coordinates between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the game lifecycle.
    
    This class manages the game state, handles user input,
    updates game objects, and renders the game screen.
    """
    
    def __init__(self, 
                 screen_width: int = 800,
                 screen_height: int = 600,
                 grid_width: int = 20,
                 grid_height: int = 15,
                 segment_size: int = 20,
                 fps: int = 10) -> None:
        """
        Initialize the game with specified parameters.
        
        Args:
            screen_width: Width of the game window in pixels
            screen_height: Height of the game window in pixels
            grid_width: Number of horizontal grid cells
            grid_height: Number of vertical grid cells
            segment_size: Size of each grid cell in pixels
            fps: Frames per second for game loop
        """
        # Game window settings
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        self.fps = fps
        
        # Game objects
        self.snake = Snake(segment_size=segment_size)
        self.food = Food(grid_width=grid_width, 
                        grid_height=grid_height, 
                        segment_size=segment_size)
        self.collision = Collision(grid_width=grid_width, 
                                  grid_height=grid_height, 
                                  segment_size=segment_size)
        
        # Game state
        self.running = False
        self.score = 0
        
        # Pygame setup
        pygame.init()
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        self.clock = pygame.time.Clock()
        
    def handle_input(self) -> None:
        """
        Handle user input for controlling the snake.
        
        Processes keyboard events to change the snake's direction.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
            elif event.type == pygame.KEYDOWN:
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
        Update game state for one frame.
        
        This method handles snake movement, collision checking,
        and food consumption logic.
        """
        # Move the snake
        self.snake.move()
        
        # Get current snake head position
        head_position = self.snake.get_head_position()
        
        # Check for collisions
        # Boundary collision
        if self.collision.check_boundary_collision(head_position):
            self.running = False
            return
            
        # Self collision
        if self.collision.check_self_collision(self.snake.get_all_segments()):
            self.running = False
            return
            
        # Food collision
        if self.collision.check_food_collision(head_position, 
                                              self.food.get_position()):
            # Grow the snake
            self.snake.grow()
            
            # Increase score
            self.score += 1
            
            # Generate new food
            self.food.generate_food()
            
    def render(self) -> None:
        """
        Render the current game state to the screen.
        
        Draws the snake, food, and score on the game window.
        """
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self.snake.get_all_segments():
            pygame.draw.rect(self.screen, 
                           (0, 255, 0),  # Green color
                           pygame.Rect(segment[0], segment[1], 
                                     self.segment_size, self.segment_size))
        
        # Draw food
        food_pos = self.food.get_position()
        pygame.draw.rect(self.screen, 
                        (255, 0, 0),  # Red color
                        pygame.Rect(food_pos[0], food_pos[1], 
                                  self.segment_size, self.segment_size))
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Controls the game execution flow including input handling,
        updating game state, rendering, and frame rate control.
        
        Returns:
            A string indicating the game result ("quit" or "game_over")
        """
        self.running = True
        
        while self.running:
            # Handle input
            self.handle_input()
            
            # Update game state
            self.update()
            
            # Render graphics
            self.render()
            
            # Control frame rate
            self.clock.tick(self.fps)
            
        # Clean up
        pygame.quit()
        return "game_over"