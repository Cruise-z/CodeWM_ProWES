"""
Game orchestration module for the Python Snake Game.

This module implements the main game lifecycle and manages
the interaction between game components.
"""

import pygame
from typing import Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Orchestrates the main game loop and manages game state."""
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 initial_snake_position: Tuple[int, int] = (100, 100),
                 segment_size: int = 20, fps: int = 10) -> None:
        """
        Initialize the Game with its parameters.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            initial_snake_position: Starting position of the snake
            segment_size: Size of each snake segment in pixels
            fps: Frames per second for the game loop
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        self.fps = fps
        
        # Initialize game components
        self.snake = Snake(initial_position=initial_snake_position,
                          segment_size=segment_size)
        self.food = Food(segment_size=segment_size)
        self.collision = Collision()
        
        # Initialize Pygame display
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        self.clock = pygame.time.Clock()
        
        # Game state
        self.running = False
        self.score = 0
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the game result ("quit" or "game_over")
        """
        self.running = True
        
        # Generate initial food
        self.food.generate_food(self.screen_width, self.screen_height,
                               self.snake.get_all_segments())
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    return "quit"
                
                if event.type == pygame.KEYDOWN:
                    # Handle direction changes
                    if event.key == pygame.K_UP:
                        self.snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self.snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self.snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self.snake.change_direction((1, 0))
            
            # Update game state
            self.snake.move()
            
            # Check for collisions
            if self.collision.check_collision(self.snake, self.food,
                                             self.screen_width, self.screen_height):
                # Check if collision was with food
                if self.collision.check_food_collision(self.snake, self.food):
                    # Grow snake and generate new food
                    self.snake.grow()
                    self.score += 1
                    self.food.generate_food(self.screen_width, self.screen_height,
                                           self.snake.get_all_segments())
                else:
                    # Game over condition
                    self.running = False
                    return "game_over"
            
            # Draw everything
            self.screen.fill((0, 0, 0))  # Clear screen with black
            self.draw_snake()
            self.draw_food()
            self.draw_score()
            pygame.display.flip()
            
            # Control game speed
            self.clock.tick(self.fps)
            
        return "quit"
    
    def draw_snake(self) -> None:
        """Draw the snake on the screen."""
        for segment in self.snake.get_all_segments():
            pygame.draw.rect(self.screen, (0, 255, 0),
                           pygame.Rect(segment[0], segment[1],
                                     self.segment_size, self.segment_size))
    
    def draw_food(self) -> None:
        """Draw the food on the screen."""
        food_pos = self.food.get_position()
        pygame.draw.rect(self.screen, (255, 0, 0),
                       pygame.Rect(food_pos[0], food_pos[1],
                                 self.segment_size, self.segment_size))
    
    def draw_score(self) -> None:
        """Draw the current score on the screen."""
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))