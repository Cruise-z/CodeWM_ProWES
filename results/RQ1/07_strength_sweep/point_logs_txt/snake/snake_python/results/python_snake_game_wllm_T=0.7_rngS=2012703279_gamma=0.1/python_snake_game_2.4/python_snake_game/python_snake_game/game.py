"""
Game orchestration module for the Python Snake Game.

This module implements the main game lifecycle, handling game states,
user input, rendering, and the primary game loop.
"""

import pygame
from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the snake game.
    
    This class manages the game state, handles user input, updates game objects,
    and controls the main game loop.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 segment_size: int = 20) -> None:
        """
        Initialize the game with specified dimensions and settings.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            segment_size: Size of each snake segment in pixels
        """
        # Game constants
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
        self.font = None
        
        # Initialize pygame
        pygame.init()
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        self.clock = pygame.time.Clock()
        
        # Load font for score display
        self.font = pygame.font.Font(None, 36)
    
    def handle_input(self) -> None:
        """
        Handle user input for controlling the snake.
        
        This method processes keyboard events to change the snake's direction.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_UP:
                    self.snake.change_direction("UP")
                elif event.key == pygame.K_DOWN:
                    self.snake.change_direction("DOWN")
                elif event.key == pygame.K_LEFT:
                    self.snake.change_direction("LEFT")
                elif event.key == pygame.K_RIGHT:
                    self.snake.change_direction("RIGHT")
    
    def update(self) -> None:
        """
        Update game state for one frame.
        
        This method moves the snake, checks for collisions, and handles
        food consumption.
        """
        # Move the snake
        self.snake.move()
        
        # Check for food collision
        if self.collision.check_food_collision(self.snake, self.food):
            # Grow the snake and generate new food
            self.snake.grow()
            self.food.generate_food()
            self.score += 10
        
        # Check for any collisions
        if self.collision.check_collision(self.snake, self.food):
            self.running = False
    
    def render(self) -> None:
        """
        Render the current game state to the screen.
        
        This method draws the snake, food, and score onto the game surface.
        """
        # Fill the screen with black background
        self.screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self.snake.segments:
            segment_rect = self.snake.get_rect(segment)
            pygame.draw.rect(self.screen, (0, 255, 0), segment_rect)
        
        # Draw food
        food_rect = self.food.get_rect()
        pygame.draw.rect(self.screen, (255, 0, 0), food_rect)
        
        # Draw score
        score_text = self.font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update the display
        pygame.display.flip()
    
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        This method controls the game execution flow, handling input, updating
        game state, rendering, and managing the game cycle until the game ends.
        
        Returns:
            A string indicating the game result ("quit" or "game_over")
        """
        self.running = True
        
        while self.running:
            # Handle input
            self.handle_input()
            
            # Update game state
            self.update()
            
            # Render the game
            self.render()
            
            # Control game speed
            self.clock.tick(10)  # 10 FPS
        
        # Clean up
        pygame.quit()
        
        # Return game result
        if not self.running:
            return "game_over"
        else:
            return "quit"