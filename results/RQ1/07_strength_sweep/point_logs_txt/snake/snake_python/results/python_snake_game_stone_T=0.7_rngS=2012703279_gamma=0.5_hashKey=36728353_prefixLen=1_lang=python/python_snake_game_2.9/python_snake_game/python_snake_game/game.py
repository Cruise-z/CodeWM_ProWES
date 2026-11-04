"""
Game orchestration module for the Python Snake Game.

This module implements the main game lifecycle, handling the game loop,
input processing, rendering, and state management.
"""

import pygame
from typing import Tuple, Optional
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Orchestrates the overall game flow and state management.
    
    This class manages the game loop, input handling, rendering, and
    coordination between game entities.
    """

    def __init__(self, 
                 screen_size: Tuple[int, int] = (800, 600),
                 grid_size: Tuple[int, int] = (40, 30),
                 segment_size: int = 20,
                 fps: int = 10) -> None:
        """
        Initialize the game with specified parameters.
        
        Args:
            screen_size: Tuple representing the screen dimensions (width, height)
            grid_size: Tuple representing the grid dimensions (width, height)
            segment_size: The width and height of each grid cell
            fps: Frames per second for the game loop
        """
        self.screen_size = screen_size
        self.grid_size = grid_size
        self.segment_size = segment_size
        self.fps = fps
        
        # Initialize game entities
        self.snake = Snake(segment_size=segment_size)
        self.food = Food(grid_size=grid_size, segment_size=segment_size)
        self.collision = Collision(screen_size=screen_size, segment_size=segment_size)
        
        # Game state
        self.score = 0
        self.game_over = False
        self.running = False
        
        # Setup pygame
        pygame.init()
        self.screen = pygame.display.set_mode(screen_size)
        pygame.display.set_caption("Python Snake Game")
        self.clock = pygame.time.Clock()
        
        # Font for score display
        self.font = pygame.font.Font(None, 36)

    def handle_input(self) -> None:
        """
        Process user input for controlling the snake.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
            elif event.type == pygame.KEYDOWN:
                if not self.game_over:
                    if event.key == pygame.K_UP:
                        self.snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self.snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self.snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self.snake.change_direction((1, 0))
                else:
                    # Restart game on spacebar when game over
                    if event.key == pygame.K_SPACE:
                        self.restart_game()

    def update(self) -> None:
        """
        Update game state including snake movement and collision checking.
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Check for wall collisions
        if self.collision.check_wall_collision(self.snake):
            self.game_over = True
            return
            
        # Check for self collisions
        if self.collision.check_self_collision(self.snake):
            self.game_over = True
            return
            
        # Check for food collision
        if self.collision.check_food_collision(self.snake, self.food):
            self.snake.grow()
            self.food.generate_food()
            self.score += 1

    def render(self) -> None:
        """
        Render all game elements to the screen.
        """
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self.snake.segments:
            rect = pygame.Rect(segment[0], segment[1], self.segment_size, self.segment_size)
            pygame.draw.rect(self.screen, (0, 255, 0), rect)
            
        # Draw food
        food_rect = self.food.get_rect()
        pygame.draw.rect(self.screen, (255, 0, 0), food_rect)
        
        # Draw score
        score_text = self.font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw game over message if needed
        if self.game_over:
            game_over_text = self.font.render("Game Over! Press SPACE to restart", True, (255, 255, 255))
            text_rect = game_over_text.get_rect(center=(self.screen_size[0]//2, self.screen_size[1]//2))
            self.screen.blit(game_over_text, text_rect)
            
        # Update display
        pygame.display.flip()

    def restart_game(self) -> None:
        """
        Reset the game to its initial state.
        """
        self.snake = Snake(segment_size=self.segment_size)
        self.food.generate_food()
        self.score = 0
        self.game_over = False

    def run_game(self) -> None:
        """
        Run the main game loop.
        """
        self.running = True
        
        while self.running:
            self.handle_input()
            self.update()
            self.render()
            self.clock.tick(self.fps)
            
        pygame.quit()