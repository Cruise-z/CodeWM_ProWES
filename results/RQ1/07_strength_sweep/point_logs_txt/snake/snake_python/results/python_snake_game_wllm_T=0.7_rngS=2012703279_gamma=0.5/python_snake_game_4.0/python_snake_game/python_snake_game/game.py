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

    def __init__(self, screen_size: Tuple[int, int] = (800, 600),
                 initial_snake_position: Tuple[int, int] = (100, 100),
                 segment_size: int = 20) -> None:
        """
        Initialize the game with screen dimensions and game settings.
        
        Args:
            screen_size: Width and height of the game window
            initial_snake_position: Starting position of the snake
            segment_size: Size of each snake and food segment
        """
        self.screen_size = screen_size
        self.segment_size = segment_size
        
        # Initialize game entities
        self.snake = Snake(initial_position=initial_snake_position,
                          segment_size=segment_size)
        self.food = Food(grid_size=(screen_size[0] // segment_size,
                                   screen_size[1] // segment_size),
                        segment_size=segment_size)
        self.collision = Collision(screen_size=screen_size,
                                  segment_size=segment_size)
        
        # Game state variables
        self.score = 0
        self.game_over = False
        self.clock = pygame.time.Clock()
        
        # Set up the display
        self.screen = pygame.display.set_mode(screen_size)
        pygame.display.set_caption("Python Snake Game")
        
    def handle_input(self) -> None:
        """
        Process user input for controlling the snake.
        
        Handles keyboard events to change snake direction.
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
        
        Moves the snake, checks for collisions, and handles food consumption.
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        snake_head = self.snake.head
        snake_segments = self.snake.segments
        
        # Check wall collision
        if self.collision.check_wall_collision(snake_head):
            self.game_over = True
            return
            
        # Check self collision
        if self.collision.check_self_collision(snake_head, snake_segments):
            self.game_over = True
            return
            
        # Check food collision
        if self.collision.check_collision(snake_head, self.food.position):
            # Grow the snake and increase score
            self.snake.grow()
            self.score += 1
            
            # Generate new food position
            self.food.generate_food(snake_segments)
            
    def draw_game_elements(self) -> None:
        """
        Render all game elements on the screen.
        
        Draws the snake, food, and score display.
        """
        # Fill the screen with background color
        self.screen.fill((0, 0, 0))  # Black background
        
        # Draw the snake
        for segment in self.snake.segments:
            pygame.draw.rect(self.screen, (0, 255, 0), 
                           pygame.Rect(segment[0], segment[1], 
                                     self.segment_size, self.segment_size))
        
        # Draw the food
        pygame.draw.rect(self.screen, (255, 0, 0), 
                       pygame.Rect(self.food.position[0], self.food.position[1], 
                                 self.segment_size, self.segment_size))
        
        # Display score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update the display
        pygame.display.flip()
        
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        Continues until the game is over, handling input, updating state,
        and rendering the game.
        """
        # Game loop
        while not self.game_over:
            # Handle user input
            self.handle_input()
            
            # Update game state
            self.update_game_state()
            
            # Render game elements
            self.draw_game_elements()
            
            # Control game speed
            self.clock.tick(10)  # 10 FPS
            
        # Game over: Display final score
        font = pygame.font.Font(None, 72)
        game_over_text = font.render("Game Over!", True, (255, 255, 255))
        score_text = font.render(f"Final Score: {self.score}", True, (255, 255, 255))
        
        # Center the text on screen
        game_over_rect = game_over_text.get_rect(center=(self.screen_size[0]//2, 
                                                        self.screen_size[1]//2 - 50))
        score_rect = score_text.get_rect(center=(self.screen_size[0]//2, 
                                                self.screen_size[1]//2 + 50))
        
        # Display game over message and final score
        self.screen.blit(game_over_text, game_over_rect)
        self.screen.blit(score_text, score_rect)
        pygame.display.flip()
        
        # Wait a moment before quitting
        pygame.time.wait(3000)