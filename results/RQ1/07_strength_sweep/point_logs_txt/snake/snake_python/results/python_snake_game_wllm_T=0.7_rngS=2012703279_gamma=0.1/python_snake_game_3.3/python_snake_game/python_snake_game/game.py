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
    Main game class that orchestrates the snake game.
    
    This class manages the game loop, user input, collision detection,
    and game state transitions.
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
        
    def handle_input(self) -> None:
        """
        Handle user input for controlling the snake.
        
        Processes keyboard events to change the snake's direction.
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
        
        This includes moving the snake, checking collisions,
        and updating the score when food is eaten.
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        head_pos = self.snake.head
        segments = self.snake.segments
        
        # Check wall collision
        if self.collision.check_wall_collision(head_pos):
            self.game_over = True
            return
            
        # Check self collision
        if self.collision.check_self_collision(head_pos, segments):
            self.game_over = True
            return
            
        # Check food collision
        if self.collision.check_food_collision(head_pos, self.food.get_position()):
            # Grow the snake and generate new food
            self.snake.grow()
            self.food.generate_food(segments)
            self.score += 10
    
    def draw(self) -> None:
        """
        Draw all game elements to the screen.
        
        Renders the snake, food, and score display.
        """
        # Fill the screen with black background
        self.screen.fill((0, 0, 0))
        
        # Draw snake segments
        for segment in self.snake.segments:
            pygame.draw.rect(
                self.screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self.segment_size, self.segment_size)
            )
        
        # Draw food
        food_pos = self.food.get_position()
        pygame.draw.rect(
            self.screen,
            (255, 0, 0),  # Red color
            pygame.Rect(food_pos[0], food_pos[1], self.segment_size, self.segment_size)
        )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw game over message if applicable
        if self.game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
            restart_font = pygame.font.Font(None, 36)
            restart_text = restart_font.render("Press SPACE to restart", True, (255, 255, 255))
            
            # Center the text on screen
            game_over_rect = game_over_text.get_rect(center=(self.screen_width//2, self.screen_height//2 - 30))
            restart_rect = restart_text.get_rect(center=(self.screen_width//2, self.screen_height//2 + 30))
            
            self.screen.blit(game_over_text, game_over_rect)
            self.screen.blit(restart_text, restart_rect)
        
        # Update the display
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
        Main game loop runner.
        
        Returns:
            A string indicating the game status
        """
        self.running = True
        
        while self.running:
            # Handle input
            self.handle_input()
            
            # Update game state
            self.update()
            
            # Draw everything
            self.draw()
            
            # Control game speed
            self.clock.tick(10)  # 10 FPS
            
            # Check if user wants to quit
            if not self.running:
                break
        
        return "Game ended successfully"