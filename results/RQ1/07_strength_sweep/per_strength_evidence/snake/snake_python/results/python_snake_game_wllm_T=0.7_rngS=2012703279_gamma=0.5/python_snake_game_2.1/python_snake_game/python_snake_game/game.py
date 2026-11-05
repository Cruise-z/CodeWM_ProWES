"""
Game orchestration module for the Python Snake Game.

This module handles the main game loop, user input processing,
and coordination between game entities.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Orchestrates the main game logic and flow.
    
    Manages the game state, user input, and interactions between
    the snake, food, and collision detection systems.
    """
    
    def __init__(self, 
                 screen_width: int = 800,
                 screen_height: int = 600,
                 segment_size: int = 20,
                 initial_snake_position: Tuple[int, int] = (400, 300)) -> None:
        """
        Initialize the game with default parameters.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            segment_size: Size of each snake segment and grid cell in pixels
            initial_snake_position: Starting position of the snake's head
        """
        # Game configuration
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        
        # Create game entities
        self.snake = Snake(initial_snake_position, segment_size)
        self.food = Food(
            grid_width=screen_width // segment_size,
            grid_height=screen_height // segment_size,
            segment_size=segment_size
        )
        
        # Game state
        self.score = 0
        self.game_over = False
        self.clock = pygame.time.Clock()
        
        # Setup display
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
    def handle_input(self) -> None:
        """
        Process user input for controlling the snake.
        
        Handles keyboard events to change the snake's direction.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.game_over = True
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_UP:
                    self.snake.change_direction((0, -1))
                elif event.key == pygame.K_DOWN:
                    self.snake.change_direction((0, 1))
                elif event.key == pygame.K_LEFT:
                    self.snake.change_direction((-1, 0))
                elif event.key == pygame.K_RIGHT:
                    self.snake.change_direction((1, 0))
                    
    def update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        Handles snake movement, collision detection, and food consumption.
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        snake_head = self.snake.head
        food_position = self.food.position
        
        # Check wall collision
        if Collision.check_collision_with_walls(
            snake_head, 
            self.screen_width, 
            self.screen_height, 
            self.segment_size
        ):
            self.game_over = True
            return
            
        # Check self collision
        if Collision.check_collision_with_self(self.snake.segments):
            self.game_over = True
            return
            
        # Check food collision
        if Collision.check_collision_with_food(snake_head, food_position):
            self.snake.grow()
            self.food.generate_food()
            self.score += 1
            
    def render(self) -> None:
        """
        Render the current game state to the screen.
        
        Draws the snake, food, and score on the game surface.
        """
        # Fill the screen with background color
        self.screen.fill((0, 0, 0))  # Black background
        
        # Draw snake
        for segment in self.snake.segments:
            pygame.draw.rect(
                self.screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self.segment_size, self.segment_size)
            )
            
        # Draw food
        pygame.draw.rect(
            self.screen,
            (255, 0, 0),  # Red color
            pygame.Rect(self.food.position[0], self.food.position[1], 
                       self.segment_size, self.segment_size)
        )
        
        # Display score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update the display
        pygame.display.flip()
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Controls the game execution flow until the game ends.
        
        Returns:
            A string indicating the game result ("game_over" or "quit")
        """
        running = True
        
        while running and not self.game_over:
            # Handle user input
            self.handle_input()
            
            # Update game state
            self.update_game_state()
            
            # Render the game
            self.render()
            
            # Control game speed
            self.clock.tick(10)  # 10 FPS
            
        # Handle game over
        if self.game_over:
            # Display game over message
            font = pygame.font.Font(None, 72)
            game_over_text = font.render("GAME OVER", True, (255, 255, 255))
            text_rect = game_over_text.get_rect(center=(self.screen_width//2, self.screen_height//2))
            self.screen.blit(game_over_text, text_rect)
            pygame.display.flip()
            
            # Wait a bit before quitting
            pygame.time.wait(2000)
            
        return "game_over"