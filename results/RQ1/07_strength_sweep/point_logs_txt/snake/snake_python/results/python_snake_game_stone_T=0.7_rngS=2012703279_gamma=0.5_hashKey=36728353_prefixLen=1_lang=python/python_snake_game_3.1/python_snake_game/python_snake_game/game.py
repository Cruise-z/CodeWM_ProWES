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
    Orchestrates the main game logic and flow.
    
    This class manages the game state, processes user input, updates game objects,
    and handles rendering of the game elements.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 grid_size: int = 20, initial_speed: int = 10) -> None:
        """
        Initialize the game with specified parameters.
        
        Args:
            screen_width: Width of the game window
            screen_height: Height of the game window
            grid_size: Size of the grid cells for positioning
            initial_speed: Initial game speed (frames per second)
        """
        # Game window setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Game objects
        self.snake = Snake(segment_size=grid_size)
        self.food = Food(grid_size=grid_size, screen_width=screen_width, 
                        screen_height=screen_height)
        self.collision = Collision(screen_width=screen_width, screen_height=screen_height)
        
        # Game state
        self.score = 0
        self.game_over = False
        self.speed = initial_speed
        self.clock = pygame.time.Clock()
        
        # Font for score display
        self.font = pygame.font.Font(None, 36)

    def handle_input(self) -> None:
        """
        Process user input events.
        
        Handles keyboard input for changing snake direction and quitting the game.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.game_over = True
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
                    # Restart game if spacebar is pressed after game over
                    if event.key == pygame.K_SPACE:
                        self.restart_game()

    def update(self) -> None:
        """
        Update game state for one frame.
        
        Moves the snake, checks for collisions, and handles food consumption.
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Check for food collision
        if self.collision.check_food_collision(self.snake, self.food):
            self.snake.grow()
            self.food.generate_food()
            self.score += 10
            
        # Check for any collision
        if self.collision.check_collision(self.snake, self.food):
            self.game_over = True

    def render(self) -> None:
        """
        Render all game elements to the screen.
        
        Draws the snake, food, and score display.
        """
        # Fill screen with black background
        self.screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self.snake.segments:
            pygame.draw.rect(self.screen, (0, 255, 0),
                           pygame.Rect(segment[0], segment[1], 
                                     self.snake.segment_size, self.snake.segment_size))
        
        # Draw food
        pygame.draw.rect(self.screen, (255, 0, 0),
                       self.food.get_rect())
        
        # Draw score
        score_text = self.font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw game over message if needed
        if self.game_over:
            game_over_text = self.font.render("Game Over! Press SPACE to restart", 
                                             True, (255, 255, 255))
            text_rect = game_over_text.get_rect(center=(self.screen_width//2, 
                                                      self.screen_height//2))
            self.screen.blit(game_over_text, text_rect)
        
        # Update display
        pygame.display.flip()

    def restart_game(self) -> None:
        """
        Reset the game to its initial state.
        
        Clears the score, resets the snake, and generates new food.
        """
        self.snake = Snake(segment_size=self.snake.segment_size)
        self.food.generate_food()
        self.score = 0
        self.game_over = False

    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            String indicating the outcome of the game run
        """
        running = True
        
        while running and not self.game_over:
            self.handle_input()
            self.update()
            self.render()
            self.clock.tick(self.speed)
            
            # Check for quit event
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                    
        return "Game ended successfully"