"""
Game orchestration module for the Python Snake Game.

This module implements the main game lifecycle, handling game states,
user input, and coordinating between different game entities.
"""

import pygame
import sys
from typing import Tuple, Optional
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game controller that orchestrates the snake game.
    
    This class manages the game loop, handles user input, updates game state,
    and renders the game elements on screen.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 segment_size: int = 20) -> None:
        """
        Initialize the game with default settings.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            segment_size: Size of each snake segment in pixels
        """
        # Game configuration
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        
        # Initialize game entities
        self.snake = Snake((screen_width // 2, screen_height // 2), segment_size)
        self.food = Food(segment_size, screen_width, screen_height)
        self.collision = Collision(screen_width, screen_height, segment_size)
        
        # Game state
        self.running = False
        self.score = 0
        self.game_over = False
        
        # Pygame setup
        pygame.display.set_caption("Python Snake Game")
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        self.clock = pygame.time.Clock()
        
        # Colors
        self.BLACK = (0, 0, 0)
        self.WHITE = (255, 255, 255)
        self.GREEN = (0, 255, 0)
        self.RED = (255, 0, 0)
        
    def handle_input(self) -> None:
        """
        Handle user input for changing snake direction.
        
        Processes keyboard events to update the snake's direction.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
            elif event.type == pygame.KEYDOWN:
                if not self.game_over:
                    # Handle arrow key inputs for direction changes
                    if event.key == pygame.K_UP:
                        self.snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self.snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self.snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self.snake.change_direction((1, 0))
                else:
                    # Restart game on spacebar after game over
                    if event.key == pygame.K_SPACE:
                        self.restart_game()
    
    def update(self) -> None:
        """
        Update game state for one frame.
        
        This method handles snake movement, collision detection, and food consumption.
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        head_position = self.snake.head
        segments = self.snake.segments
        food_position = self.food.get_position()
        
        # Check wall collision
        if self.collision.check_wall_collision(head_position):
            self.game_over = True
            return
            
        # Check self collision
        if self.collision.check_self_collision(head_position, segments):
            self.game_over = True
            return
            
        # Check food collision
        if self.collision.check_food_collision(head_position, food_position):
            # Grow the snake and increase score
            self.snake.grow()
            self.score += 10
            
            # Generate new food position
            self.food.generate_food(segments)
    
    def render(self) -> None:
        """
        Render all game elements to the screen.
        
        Draws the snake, food, and score display on the game surface.
        """
        # Fill background
        self.screen.fill(self.BLACK)
        
        # Draw snake
        for segment in self.snake.segments:
            pygame.draw.rect(
                self.screen, 
                self.GREEN, 
                pygame.Rect(segment[0], segment[1], self.segment_size, self.segment_size)
            )
        
        # Draw food
        food_pos = self.food.get_position()
        pygame.draw.rect(
            self.screen, 
            self.RED, 
            pygame.Rect(food_pos[0], food_pos[1], self.segment_size, self.segment_size)
        )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, self.WHITE)
        self.screen.blit(score_text, (10, 10))
        
        # Draw game over message if applicable
        if self.game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, self.WHITE)
            restart_font = pygame.font.Font(None, 36)
            restart_text = restart_font.render("Press SPACE to restart", True, self.WHITE)
            
            # Center the text
            game_over_rect = game_over_text.get_rect(center=(self.screen_width//2, self.screen_height//2 - 30))
            restart_rect = restart_text.get_rect(center=(self.screen_width//2, self.screen_height//2 + 30))
            
            self.screen.blit(game_over_text, game_over_rect)
            self.screen.blit(restart_text, restart_rect)
        
        # Update display
        pygame.display.flip()
    
    def restart_game(self) -> None:
        """
        Reset the game state to start a new game.
        """
        self.snake.reset((self.screen_width // 2, self.screen_height // 2))
        self.food.generate_food(self.snake.segments)
        self.score = 0
        self.game_over = False
    
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the outcome of the game ("quit", "game_over")
        """
        self.running = True
        
        while self.running:
            # Handle input
            self.handle_input()
            
            # Update game state
            self.update()
            
            # Render everything
            self.render()
            
            # Control game speed
            self.clock.tick(10)  # 10 FPS
            
            # Break loop if game is quit
            if not self.running:
                break
        
        return "quit" if not self.running else "game_over"